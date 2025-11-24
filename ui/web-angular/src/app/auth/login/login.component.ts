import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { AuthService } from '../auth.service';
import { LoginViewModel } from './login.viewmodel';
import { FormBuilder } from '@angular/forms';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.scss']
})
export class LoginComponent {
  vm: LoginViewModel;

  constructor(private fb: FormBuilder, private auth: AuthService, private router: Router) {
    this.vm = new LoginViewModel(this.fb);
  }

  togglePassword() {
    this.vm.showPassword = !this.vm.showPassword;
  }

  submit() {
    if (this.vm.form.invalid) {
      this.vm.form.markAllAsTouched();
      return;
    }
    this.vm.loading = true;
    const username = this.vm.username?.value;
    const password = this.vm.password?.value;

    // For quick UI testing, the AuthService may be mocked to return success immediately.
    this.auth.login(username, password).subscribe({
      next: () => {
        this.vm.loading = false;
        this.router.navigate(['/']);
      },
      error: (err) => {
        this.vm.loading = false;
        this.vm.error = err?.error?.message || 'Login failed';
      }
    });
  }
}
