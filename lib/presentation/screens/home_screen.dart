import 'package:flutter/material.dart';

class HomeScreen extends StatelessWidget {
  static const routeName = '/home';
  const HomeScreen({Key? key}) : super(key: key);

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('Home'),
        leading: IconButton(
          icon: const Icon(Icons.person),
          onPressed: () {
            // TODO: navigate to Profile screen
          },
        ),
      ),
      body: const Center(child: Text('Welcome to the Home Screen')),
    );
  }
}
