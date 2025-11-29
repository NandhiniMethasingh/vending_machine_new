import 'package:dartz/dartz.dart';

import '../../../core/constants/app_constants.dart';
import '../entities/user_entity.dart';
import '../repositories/auth_repository.dart';

class RegisterUser {
  final AuthRepository repository;

  RegisterUser(this.repository);

  Future<Either<String, UserEntity>> call({
    required String name,
    required String email,
    required String password,
  }) async {
    if (name.isEmpty) {
      return const Left(AppConstants.nameRequired);
    }

    if (email.isEmpty) {
      return const Left(AppConstants.emailRequired);
    }

    final emailRegex = RegExp(r'^[\w\.-]+@[\w\.-]+\.[A-Za-z]{2,}$');
    print('🔍 Debug: Email being validated: "$email"');
    print('🔍 Debug: Regex match result: ${emailRegex.hasMatch(email)}');
    if (!emailRegex.hasMatch(email)) {
      return const Left(AppConstants.invalidEmail);
    }

    if (password.isEmpty) {
      return const Left(AppConstants.passwordRequired);
    }

    if (password.length < 6) {
      return const Left(AppConstants.passwordMinLength);
    }

    return repository.register(name, email, password);
  }
}
