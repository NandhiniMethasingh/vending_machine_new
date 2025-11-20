import 'dart:convert';
import 'dart:io';

import 'package:http/http.dart' as http;

import '../constants/app_constants.dart';

class ApiClient {
  final String _baseHost; // e.g. "10.0.2.2:3000" or "localhost:3000"

  ApiClient({String? baseHost}) : _baseHost = baseHost ?? AppConstants.baseUrl;

  Future<dynamic> post(String path,
      {Map<String, dynamic>? body, Map<String, String>? headers}) async {
    final uri = Uri.http(_baseHost, '${AppConstants.apiVersion}$path');

    print('🌐 API Request: POST $uri');
    print('📦 Request Body: ${jsonEncode(body ?? {})}');

    try {
      final response = await http.post(
        uri,
        headers: {
          'Content-Type': 'application/json',
          ...?headers,
        },
        body: jsonEncode(body ?? <String, dynamic>{}),
      );
      print('✅ Response Status: ${response.statusCode}');
      print('📄 Response Body: ${response.body}');
      return _handleResponse(response);
    } on SocketException catch (e) {
      print('❌ Connection Error: $e');
      throw Exception(AppConstants.connectionError);
    } catch (e) {
      print('❌ Unexpected Error: $e');
      rethrow;
    }
  }

  dynamic _handleResponse(http.Response response) {
    final statusCode = response.statusCode;
    if (statusCode >= 200 && statusCode < 300) {
      if (response.body.isEmpty) return null;
      return jsonDecode(response.body);
    }

    throw Exception('HTTP $statusCode: ${response.body}');
  }
}

