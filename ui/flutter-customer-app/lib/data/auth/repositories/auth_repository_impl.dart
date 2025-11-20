import 'dart:convert';

import 'package:dartz/dartz.dart';
import 'package:shared_preferences/shared_preferences.dart';

import '../../../core/constants/app_constants.dart';
import '../../../core/network/api_client.dart';
import '../../../domain/auth/entities/user_entity.dart';
import '../../../domain/auth/repositories/auth_repository.dart';

class AuthRepositoryImpl implements AuthRepository {
  final ApiClient apiClient;
  final SharedPreferences prefs;

  AuthRepositoryImpl({required this.apiClient, required this.prefs});

  @override
  Future<Either<String, UserEntity>> login(String email, String password) async {
    try {
      final response = await apiClient.post(
        AppConstants.loginEndpoint,
        body: {
          'email': email,
          'password': password,
        },
      );

      // Expected shape from intermediate-server:
      // { id, name, email, role, token }
      if (response is Map<String, dynamic>) {
        // Check if this is a direct response (not wrapped in success/data)
        if (response.containsKey('token') && response.containsKey('email')) {
          final user = UserEntity(
            id: (response['id'] ?? '').toString(),
            name: response['name'] as String? ?? '',
            email: response['email'] as String? ?? '',
            token: response['token'] as String?,
          );
          await _persistUser(user);
          return Right(user);
        }
        // Check if this is a wrapped response (success/data)
        else if (response['success'] == true) {
          final data = response['data'] as Map<String, dynamic>;
          final user = UserEntity(
            id: (data['id'] ?? '').toString(),
            name: data['name'] as String? ?? '',
            email: data['email'] as String? ?? '',
            token: data['token'] as String?,
          );
          await _persistUser(user);
          return Right(user);
        }
      }

      final message = (response is Map<String, dynamic>)
          ? (response['message'] as String? ??
              response['error'] as String? ??
              AppConstants.unexpectedError)
          : AppConstants.unexpectedError;
      return Left(message);
    } catch (e) {
      return const Left(AppConstants.serverError);
    }
  }

  @override
  Future<Either<String, UserEntity>> register(
    String name,
    String email,
    String password,
  ) async {
    try {
      final response = await apiClient.post(
        AppConstants.registerEndpoint,
        body: {
          'name': name,
          'email': email,
          'password': password,
        },
      );

      if (response is Map<String, dynamic>) {
        // Check if this is a direct response (not wrapped in success/data)
        if (response.containsKey('token') && response.containsKey('email')) {
          final user = UserEntity(
            id: (response['id'] ?? '').toString(),
            name: response['name'] as String? ?? '',
            email: response['email'] as String? ?? '',
            token: response['token'] as String?,
          );
          await _persistUser(user);
          return Right(user);
        }
        // Check if this is a wrapped response (success/data)
        else if (response['success'] == true) {
          final data = response['data'] as Map<String, dynamic>;
          final user = UserEntity(
            id: (data['id'] ?? '').toString(),
            name: data['name'] as String? ?? '',
            email: data['email'] as String? ?? '',
            token: data['token'] as String?,
          );
          await _persistUser(user);
          return Right(user);
        }
      }

      final message = (response is Map<String, dynamic>)
          ? (response['message'] as String? ??
              response['error'] as String? ??
              AppConstants.unexpectedError)
          : AppConstants.unexpectedError;
      return Left(message);
    } catch (e) {
      return const Left(AppConstants.serverError);
    }
  }

  @override
  Future<UserEntity?> getCurrentUser() async {
    final raw = prefs.getString(AppConstants.userDataKey);
    if (raw == null) return null;
    try {
      final map = jsonDecode(raw) as Map<String, dynamic>;
      return UserEntity.fromJson(map);
    } catch (_) {
      return null;
    }
  }

  @override
  Future<void> logout() async {
    await prefs.remove(AppConstants.userDataKey);
    await prefs.remove(AppConstants.authTokenKey);
  }

  Future<void> _persistUser(UserEntity user) async {
    await prefs.setString(AppConstants.userDataKey, jsonEncode(user.toJson()));
    if (user.token != null) {
      await prefs.setString(AppConstants.authTokenKey, user.token!);
    }
  }
}
