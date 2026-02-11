import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { InputTextModule } from 'primeng/inputtext';
import { ButtonModule } from 'primeng/button';
import { CartService } from '../services/cart.service';
import { AuthService } from '../services/auth.service';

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
    private cartService: CartService,
    private authService: AuthService,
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
      next: (res: any) => {
        localStorage.setItem('isLoggedIn', 'true');
        localStorage.setItem('JWT_TOKEN', res.data);
        console.log('JWT TOKEN:', res.data);}

    this.authService.login(payload).subscribe({
      next: (res: any) => {
        localStorage.setItem('isLoggedIn', 'true');
        localStorage.setItem('JWT_TOKEN', res.data);
        console.log('Login successful, token stored in localStorage', res.data);

        localStorage.setItem('userName', this.email.split('@')[0]);
        localStorage.setItem('userEmail', this.email);

        // Profile data for profile page
        const profile = {
          username: this.email.split('@')[0],
          email: this.email,
          mobile: ''
        };
        localStorage.setItem('userProfile', JSON.stringify(profile));

        this.router.navigate(['/home']);
      },
      error: (err: any) => {
        alert(err.error?.message || 'Invalid email or password');
      }
    });
  })
}

  goToSignup(): void {
    this.router.navigate(['/create-account']);
  }
}

