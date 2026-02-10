import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { InputTextModule } from 'primeng/inputtext';
import { ButtonModule } from 'primeng/button';
import { CartService } from '../services/cart.service';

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
  password = '';
  showPassword = false;

  constructor(
    private router: Router,
    private cartService: CartService
  ) {}

  togglePassword(): void {
    this.showPassword = !this.showPassword;
  }

isValidGmail(email: string): boolean {
  if (!email) return false;
  const gmailPattern = /^[a-zA-Z0-9._%+-]+@gmail\.com$/;
  return gmailPattern.test(email);
}

isValidPassword(password: string): boolean {
  if (!password) return false;
  const passwordPattern = /^(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&*]).{6,}$/;
  return passwordPattern.test(password);
}

  login(): void {
    this.formSubmitted = true;

    if (!this.email || !this.password) {
      return;
    }

    if (!this.isValidGmail(this.email)) {
      alert('Please enter a valid Gmail address');
      return;
    }

    if (!this.isValidPassword(this.password)) {
      alert('Password must contain uppercase, lowercase, special character (@#$%^&*), and be at least 6 characters');
      return;
    }

    const payload = {
      email: this.email,
      password: this.password
    };

    this.cartService.login(payload).subscribe({
      next: (res) => {
        // 🔍 STEP 1 — SEE JWT IN CONSOLE
        console.log('JWT TOKEN:', res.data);

        // 🔐 STEP 2 — SAVE JWT (MATCH INTERCEPTOR KEY)
        localStorage.setItem('JWT_TOKEN', res.data);

        // ✅ STEP 3 — NAVIGATE
        this.router.navigate(['/home']);
      },
      error: (err) => {
        alert(err.error?.message || 'Invalid email or password');
      }
    });
  }

  goToSignup(): void {
    this.router.navigate(['/create-account']);
  }
}

