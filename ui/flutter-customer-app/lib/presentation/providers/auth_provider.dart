import 'package:flutter/foundation.dart';

import '../../domain/auth/entities/user_entity.dart';
import '../../domain/auth/usecases/login_user.dart';
import '../../domain/auth/usecases/register_user.dart';

class AuthProvider with ChangeNotifier {
  final LoginUser loginUserUseCase;
  final RegisterUser registerUserUseCase;

  UserEntity? _user;
  bool _isLoading = false;
  String? _error;

  AuthProvider({
    required this.loginUserUseCase,
    required this.registerUserUseCase,
  });

  UserEntity? get user => _user;
  bool get isLoading => _isLoading;
  String? get error => _error;
  bool get isLoggedIn => _user != null;

  Future<bool> login(String email, String password) async {
    print('🔑 Login attempt: $email');
    _isLoading = true;
    _error = null;
    notifyListeners();

    final result = await loginUserUseCase(email: email, password: password);

    return result.fold((l) {
      print('❌ Login failed: $l');
      _error = l;
      _isLoading = false;
      notifyListeners();
      return false;
    }, (r) {
      print('✅ Login success: ${r.email}');
      _user = r;
      _isLoading = false;
      notifyListeners();
      return true;
    });
  }

  Future<bool> register(String name, String email, String password) async {
    _isLoading = true;
    _error = null;
    notifyListeners();

    final result = await registerUserUseCase(
      name: name,
      email: email,
      password: password,
    );

    return result.fold((l) {
      _error = l;
      _isLoading = false;
      notifyListeners();
      return false;
    }, (r) {
      _user = r;
      _isLoading = false;
      notifyListeners();
      return true;
    });
  }

  void logout() {
    _user = null;
    _error = null;
    _isLoading = false;
    notifyListeners();
  }
}

