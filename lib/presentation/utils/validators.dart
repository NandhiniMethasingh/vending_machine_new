class Validators {
  static final RegExp _emailReg = RegExp(r"^[\w-\.]+@([\w-]+\.)+[\w-]{2,4}$");
  static final RegExp _mobileReg = RegExp(r'^\d{10}$');

  static bool isEmail(String s) => _emailReg.hasMatch(s);
  static bool isMobile(String s) => _mobileReg.hasMatch(s);
  static bool isEmailOrMobile(String s) => isEmail(s) || isMobile(s);
}
