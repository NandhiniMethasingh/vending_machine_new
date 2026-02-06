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
  phone = '';
  password = '';
  showPassword: boolean = false;

 
  constructor(
  private router: Router,
  private cartService: CartService
) {}
 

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
  this.formSubmitted = true;

  if (!this.email || !this.password) {
    return;
  }

  const payload = {
    email: this.email,
    password: this.password
  };

 this.cartService.login(payload).subscribe({
  next: (res) => {

    // 🔍 STEP 3.1 — VERIFY TOKEN
    console.log('JWT TOKEN:', res.data);

    // 🔐 STEP 3.2 — SAVE TOKEN (KEY MUST MATCH INTERCEPTOR)
    localStorage.setItem('JWT_TOKEN', res.data);

    // ✅ STEP 3.3 — NAVIGATE
    this.router.navigate(['/home']);
  },
  error: (err) => {
    alert(err.error?.message || 'Invalid email or password');
  }
});
}


  goToSignup() {
  this.router.navigate(['/create-account']);
}
}
