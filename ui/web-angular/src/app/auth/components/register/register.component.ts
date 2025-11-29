import { Component } from '@angular/core';
import { RegisterViewModel } from '../../viewmodels/register.viewmodel';
import { FormBuilder, ReactiveFormsModule } from '@angular/forms';
import { AuthShellComponent } from '../../../shared/ui/auth-shell/auth-shell.component';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [ReactiveFormsModule, AuthShellComponent, CommonModule],
  templateUrl: './register.component.html',
  styleUrls: ['./register.component.scss'],
  providers: [RegisterViewModel, FormBuilder],
})
export class RegisterComponent {
  constructor(public vm: RegisterViewModel) {}
}
