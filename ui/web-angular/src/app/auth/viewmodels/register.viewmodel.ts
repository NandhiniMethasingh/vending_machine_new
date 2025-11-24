import { Injectable } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../services/auth.service';

@Injectable()
export class RegisterViewModel {
  form: FormGroup;
  isSubmitting = false;
  errorMessage: string | null = null;

  constructor(
    private fb: FormBuilder,
    private authService: AuthService,
    private router: Router
  ) {
    this.form = this.fb.group({
      username: ['', [Validators.required]],
      email: ['', [Validators.required, Validators.email]],
      mobile: ['', [Validators.required, Validators.pattern(/^\d{10}$/)]],
      password: ['', [Validators.required, Validators.minLength(6)]],
      confirmPassword: ['', [Validators.required]],
    });
  }

  private passwordsMatch(): boolean {
    const { password, confirmPassword } = this.form.value;
    return password === confirmPassword;
  }

  submit(): void {
    this.errorMessage = null;

    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }

    if (!this.passwordsMatch()) {
      this.errorMessage = 'Password and Confirm Password must match.';
      return;
    }

    this.isSubmitting = true;

    this.authService.register(this.form.value).subscribe({
      next: () => {
        this.isSubmitting = false;
        this.router.navigateByUrl('/auth/login');
      },
      error: (err) => {
        this.isSubmitting = false;
        this.errorMessage = err?.message ?? 'Signup failed. Please try again.';
      },
    });
  }
}
