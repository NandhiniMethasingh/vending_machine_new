// ui/web-angular/src/app/auth/login/login.component.ts
import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { FormBuilder, ReactiveFormsModule } from '@angular/forms';

import { AuthService } from '../auth.service';
import { LoginViewModel } from './login.viewmodel';

@Component({
  selector: 'app-login',
  standalone: true,                             // standalone component
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.scss'],
  imports: [CommonModule, ReactiveFormsModule]  // for *ngIf + formGroup
})
export class LoginComponent {
  vm: LoginViewModel;

  constructor(
    private fb: FormBuilder,
    private auth: AuthService,
    private router: Router
  ) {
    // init the view-model with a FormGroup
    this.vm = new LoginViewModel(this.fb);
  }

  // ✅ this is what (click)="togglePassword()" calls
  togglePassword(): void {
    this.vm.showPassword = !this.vm.showPassword;
  }

  // ✅ this is what (ngSubmit)="submit()" calls
  submit(): void {
    if (this.vm.form.invalid) {
      this.vm.form.markAllAsTouched();
      return;
    }

    this.vm.loading = true;

    const username = this.vm.username?.value;
    const password = this.vm.password?.value;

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
