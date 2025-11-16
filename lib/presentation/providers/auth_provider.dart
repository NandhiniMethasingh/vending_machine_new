import 'package:flutter/material.dart';
import '../../domain/entities/user.dart';
import '../../domain/usecases/login_user.dart';
import '../../domain/usecases/register_user.dart';

enum AuthStatus { idle, loading, success, error }

class AuthProvider extends ChangeNotifier {
  final RegisterUser registerUser;
  final LoginUser loginUser;

  AuthStatus status = AuthStatus.idle;
  String? errorMessage;
  User? currentUser;

  AuthProvider({required this.registerUser, required this.loginUser});

  Future<bool> register({
    required String name,
    required String mobile,
    required String email,
    required String password,
  }) async {
    status = AuthStatus.loading;
    notifyListeners();

    final user = User(name: name, mobile: mobile, email: email, password: password);
    final ok = await registerUser.execute(user);
    if (ok) {
      status = AuthStatus.success;
      notifyListeners();
      return true;
    } else {
      status = AuthStatus.error;
      errorMessage = 'User with same email or mobile already exists';
      notifyListeners();
      return false;
    }
  }

  Future<bool> login({required String username, required String password}) async {
    status = AuthStatus.loading;
    notifyListeners();

    final u = await loginUser.execute(username: username, password: password);
    if (u != null) {
      currentUser = u;
      status = AuthStatus.success;
      notifyListeners();
      return true;
    } else {
      errorMessage = 'Invalid credentials';
      status = AuthStatus.error;
      notifyListeners();
      return false;
    }
  }

  void reset() {
    status = AuthStatus.idle;
    errorMessage = null;
    notifyListeners();
  }
}
