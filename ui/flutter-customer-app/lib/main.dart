import 'package:flutter/material.dart';
import 'package:provider/provider.dart';
import 'package:shared_preferences/shared_preferences.dart';

import 'package:vending_machine_customer/core/theme/app_theme.dart';
import 'package:vending_machine_customer/core/network/api_client.dart';
import 'package:vending_machine_customer/data/auth/repositories/auth_repository_impl.dart';
import 'package:vending_machine_customer/domain/auth/usecases/login_user.dart';
import 'package:vending_machine_customer/domain/auth/usecases/register_user.dart';
import 'package:vending_machine_customer/presentation/providers/auth_provider.dart';
import 'package:vending_machine_customer/presentation/screens/home_screen.dart';
import 'package:vending_machine_customer/presentation/screens/login_screen.dart';
import 'package:vending_machine_customer/presentation/screens/registration_screen.dart';

Future<void> main() async {
  WidgetsFlutterBinding.ensureInitialized();
  final prefs = await SharedPreferences.getInstance();
  final apiClient = ApiClient();
  final authRepository = AuthRepositoryImpl(apiClient: apiClient, prefs: prefs);
  final loginUser = LoginUser(authRepository);
  final registerUser = RegisterUser(authRepository);

  runApp(MyApp(
    loginUser: loginUser,
    registerUser: registerUser,
  ));
}

class MyApp extends StatelessWidget {
  final LoginUser loginUser;
  final RegisterUser registerUser;

  const MyApp({
    super.key,
    required this.loginUser,
    required this.registerUser,
  });

  @override
  Widget build(BuildContext context) {
    return ChangeNotifierProvider(
      create: (context) => AuthProvider(
        loginUserUseCase: loginUser,
        registerUserUseCase: registerUser,
      ),
      child: MaterialApp(
        title: 'Vending Machine',
        debugShowCheckedModeBanner: false,
        theme: AppTheme.lightTheme,
        initialRoute: '/',
        routes: {
          '/': (context) => const LoginScreen(),
          '/register': (context) => const RegistrationScreen(),
          '/home': (context) => const HomeScreen(),
        },
      ),
    );
  }
}