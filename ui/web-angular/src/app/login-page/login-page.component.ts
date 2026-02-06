import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { InputTextModule } from 'primeng/inputtext';
import { ButtonModule } from 'primeng/button';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule, InputTextModule, ButtonModule],
  templateUrl: './login-page.component.html',
  styleUrls: ['./login-page.component.scss']
})
export class LoginPageComponent {

  formSubmitted = false; 
  email = '';
  phone = '';
  password = '';
  showPassword: boolean = false;

  constructor(private router: Router) {}

  togglePassword() {
    this.showPassword = !this.showPassword;
  }
isValidGmail(email: string): boolean {
  if (!email) return false;
  const gmailPattern = /^[a-zA-Z0-9._%+-]+@gmail\.com$/;
  return gmailPattern.test(email);
}

// Check password strength
isValidPassword(password: string): boolean {
  if (!password) return false;
  const passwordPattern = /^(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&*]).{6,}$/;
  return passwordPattern.test(password);
}
login() {
  this.formSubmitted = true;

  if (!this.email || !this.password) return;
  if (!this.isValidGmail(this.email)) return;
  if (!this.isValidPassword(this.password)) return;
  
  // AFTER successful login API response
    localStorage.setItem('isLoggedIn', 'true');
    localStorage.setItem('userName', this.email.split('@')[0]);
    localStorage.setItem('userEmail', this.email);
    // ✅ SAVE PROFILE DATA FOR PROFILE PAGE
    const profile = {
      username: this.email.split('@')[0], // name before @
      email: this.email,
      mobile: ''
    };
  this.router.navigate(['/home']);

}
  goToSignup() {
  this.router.navigate(['/create-account']);
}
}
