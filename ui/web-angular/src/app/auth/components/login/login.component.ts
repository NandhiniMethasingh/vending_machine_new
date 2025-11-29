import { Component } from '@angular/core';
import { LoginViewModel } from '../../viewmodels/login.viewmodel';
import { FormBuilder, ReactiveFormsModule } from '@angular/forms';
import { AuthService } from '../../services/auth.service';
import { Router } from '@angular/router';
import { AuthShellComponent } from '../../../shared/ui/auth-shell/auth-shell.component';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [ReactiveFormsModule, AuthShellComponent, CommonModule],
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
