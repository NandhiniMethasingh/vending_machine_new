import 'package:flutter/material.dart';
import 'package:provider/provider.dart';
import 'package:shared_preferences/shared_preferences.dart';

import 'data/repositories/auth_repository_impl.dart';
import 'domain/usecases/login_user.dart';
import 'domain/usecases/register_user.dart';
import 'presentation/providers/auth_provider.dart';
import 'presentation/screens/login_screen.dart';
import 'presentation/screens/registration_screen.dart';
import 'presentation/screens/home_screen.dart';

void main() async {
  WidgetsFlutterBinding.ensureInitialized();
  final prefs = await SharedPreferences.getInstance();
  final authRepo = AuthRepositoryImpl(prefs);
  final registerUsecase = RegisterUser(authRepo);
  final loginUsecase = LoginUser(authRepo);

  runApp(MyApp(
    registerUsecase: registerUsecase,
    loginUsecase: loginUsecase,
  ));
}

class MyApp extends StatelessWidget {
  final RegisterUser registerUsecase;
  final LoginUser loginUsecase;

  const MyApp({Key? key, required this.registerUsecase, required this.loginUsecase}) : super(key: key);

  @override
  Widget build(BuildContext context) {
    return MultiProvider(
      providers: [
        ChangeNotifierProvider<AuthProvider>(
          create: (_) => AuthProvider(registerUser: registerUsecase, loginUser: loginUsecase),
        ),
      ],
      child: MaterialApp(
        title: 'Vending App',
        theme: ThemeData(primarySwatch: Colors.indigo),
        initialRoute: LoginScreen.routeName,
        routes: {
          LoginScreen.routeName: (_) => const LoginScreen(),
          RegistrationScreen.routeName: (_) => const RegistrationScreen(),
          HomeScreen.routeName: (_) => const HomeScreen(),
        },
      ),
    );
  }
}
