import { FormBuilder, FormGroup, Validators } from '@angular/forms';

export class LoginViewModel {
  form: FormGroup;
  loading = false;
  error: string | null = null;
  showPassword = false;

  constructor(private fb: FormBuilder) {
    this.form = this.fb.group({
      username: ['', [Validators.required]],
      password: ['', [Validators.required, Validators.minLength(6)]],
      remember: [false]
    });
  }

  get username() { return this.form.get('username'); }
  get password() { return this.form.get('password'); }
}
