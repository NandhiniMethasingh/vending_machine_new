import { Component } from '@angular/core';
import { FormBuilder } from '@angular/forms';
import { AuthService } from '../auth.service';

@Component({
  selector: 'app-register',
  templateUrl: './register.component.html',
  styleUrls: ['./register.component.scss']
})
export class RegisterComponent {
  form = this.fb.group({
    username: [''],
    email: [''],
    password: [''],
    confirm: ['']
  });

  constructor(private fb: FormBuilder, private auth: AuthService) {}

  submit() {
    if (this.form.invalid) return;
    const v = this.form.value;
    this.auth.register(v.username, v.email, v.password).subscribe(() => {
      // handle success
    });
  }
}
