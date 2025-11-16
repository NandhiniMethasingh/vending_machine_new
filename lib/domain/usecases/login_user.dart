import '../entities/user.dart';
import '../repositories/auth_repository.dart';

class LoginUser {
  final AuthRepository repository;
  LoginUser(this.repository);

  Future<User?> execute({required String username, required String password}) async {
    return repository.login(username: username, password: password);
  }
}
