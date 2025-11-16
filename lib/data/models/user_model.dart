import '../../domain/entities/user.dart';
import 'dart:convert';

class UserModel extends User {
  UserModel({
    required String name,
    required String mobile,
    required String email,
    required String password,
  }) : super(name: name, mobile: mobile, email: email, password: password);

  Map<String, dynamic> toMap() {
    return {
      'name': name,
      'mobile': mobile,
      'email': email,
      'password': password,
    };
  }

  factory UserModel.fromMap(Map<String, dynamic> map) {
    return UserModel(
      name: map['name'] ?? '',
      mobile: map['mobile'] ?? '',
      email: map['email'] ?? '',
      password: map['password'] ?? '',
    );
  }

  String toJson() => json.encode(toMap());

  factory UserModel.fromJson(String source) => UserModel.fromMap(json.decode(source));
}
