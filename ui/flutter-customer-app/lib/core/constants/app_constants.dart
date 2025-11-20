class AppConstants {
  // API configuration
  // For Android emulator, 10.0.2.2 points to host machine.
  // Adjust to 'localhost:3000' if running on same machine as browser/desktop.
  static const String baseUrl = '10.0.2.2:3000';
  static const String apiVersion = '/v1';

  // Endpoints
  static const String loginEndpoint = '/auth/login';
  static const String registerEndpoint = '/auth/register';

  // Storage keys
  static const String authTokenKey = 'auth_token';
  static const String userDataKey = 'user_data';

  // Validation messages
  static const String emailRequired = 'Email is required';
  static const String invalidEmail = 'Please enter a valid email';
  static const String passwordRequired = 'Password is required';
  static const String passwordMinLength = 'Password must be at least 6 characters';
  static const String nameRequired = 'Name is required';

  // Generic messages
  static const String connectionError = 'No internet connection';
  static const String serverError = 'Server error occurred';
  static const String unexpectedError = 'An unexpected error occurred';
}
