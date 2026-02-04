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
    isValidGmail(email: string | null | undefined): boolean {
    if (!email) return false;
    return /^[a-zA-Z0-9._%+-]+@gmail\.com$/.test(email);
    }

    isValidPassword(password: string | null | undefined): boolean {
    if (!password) return false;

    const hasUpper = /[A-Z]/.test(password);
    const hasLower = /[a-z]/.test(password);
    const hasSpecial = /[@#$%^&*]/.test(password);

    return hasUpper && hasLower && hasSpecial;
    }
    login() {
    if (this.email && this.password) {
      this.router.navigate(['/home']);
    }
  }
  goToSignup() {
  this.router.navigate(['/create-account']);
}
}
