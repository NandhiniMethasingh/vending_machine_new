import { Component } from '@angular/core';
import { RegisterViewModel } from '../../viewmodels/register.viewmodel';
import { FormBuilder } from '@angular/forms';

@Component({
  selector: 'app-register',
  templateUrl: './register.component.html',
  styleUrls: ['./register.component.scss'],
  providers: [RegisterViewModel, FormBuilder],
})
export class RegisterComponent {
  constructor(public vm: RegisterViewModel) {}
}
