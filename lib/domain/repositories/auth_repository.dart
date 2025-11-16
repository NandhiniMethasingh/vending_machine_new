import '../entities/user.dart';

abstract class AuthRepository {
  /// Registers a user, returns true if success, false if user already exists
  Future<bool> register(User user);

  /// Attempts login using username (email or mobile) and password
  /// Returns the User if successful, otherwise null
  Future<User?> login({required String username, required String password});

  /// Fetch saved user profile (if any)
  Future<User?> getUser();
}
