import { Component } from '@angular/core';
import { LoginViewModel } from '../../viewmodels/login.viewmodel';
import { FormBuilder } from '@angular/forms';
import { AuthService } from '../../services/auth.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.scss'],
  providers: [
    LoginViewModel,
    // Provide FormBuilder here so ViewModel can inject it
    FormBuilder,
  ],
})
export class LoginComponent {
  constructor(public vm: LoginViewModel) {}
}
