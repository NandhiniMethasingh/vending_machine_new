import 'package:shared_preferences/shared_preferences.dart';
import '../../domain/entities/user.dart';
import '../../domain/repositories/auth_repository.dart';
import '../models/user_model.dart';

class AuthRepositoryImpl implements AuthRepository {
  static const _keyUser = 'registered_user';

  final SharedPreferences prefs;

  AuthRepositoryImpl(this.prefs);

  @override
  Future<User?> getUser() async {
    final json = prefs.getString(_keyUser);
    if (json == null) return null;
    return UserModel.fromJson(json);
  }

  @override
  Future<User?> login({required String username, required String password}) async {
    final json = prefs.getString(_keyUser);
    if (json == null) return null;

    final stored = UserModel.fromJson(json);
    // username can be email or mobile
    if ((stored.email == username || stored.mobile == username) && stored.password == password) {
      return stored;
    }
    return null;
  }

  @override
  Future<bool> register(User user) async {
    final existing = prefs.getString(_keyUser);
    if (existing != null) {
      // For this simple demo, we only allow one user. In a real app use unique keys / DB.
      // If existing user has same email or mobile, reject
      final stored = UserModel.fromJson(existing);
      if (stored.email == user.email || stored.mobile == user.mobile) {
        return false; // already exists
      }
    }
    final model = UserModel(
      name: user.name,
      mobile: user.mobile,
      email: user.email,
      password: user.password,
    );
    await prefs.setString(_keyUser, model.toJson());
    return true;
  }
}
