import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';

@Component({
  selector: 'app-create-account',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './create-account.component.html',
  styleUrls: ['./create-account.component.scss']
})
export class CreateAccountComponent {

  username = '';
  mobile = '';
  email = '';
  password = '';
  confirmPassword = '';

  constructor(private router: Router) {}

  createAccount() {
    if (this.password !== this.confirmPassword) {
      alert('Passwords do not match');
      return;
    }
      const userProfile = {
    username: this.username,
    mobile: this.mobile,
    email: this.email
  };

  // ✅ Save user profile
  localStorage.setItem('userProfile', JSON.stringify(userProfile));

  // ✅ Navigate to home
  this.router.navigate(['/home'], {
    state: { accountCreated: true }
  });


    console.log({
      username: this.username,
      mobile: this.mobile,
      email: this.email,
      password: this.password
    });

    // ✅ Navigate to home with success message flag
    this.router.navigate(['/home'], {
      state: { accountCreated: true }
    });
  }
  onClose() {
  this.router.navigate(['/']); // change route if needed
}

}   