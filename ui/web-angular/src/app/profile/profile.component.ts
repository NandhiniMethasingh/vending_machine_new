import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';

@Component({
  selector: 'app-profile',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './profile.component.html',
  styleUrls: ['./profile.component.scss']
})
export class ProfileComponent implements OnInit {

  name: string = '';
  email: string = '';

  constructor(private router: Router) {}

  ngOnInit() {
    // Get data saved during login
    const storedName = localStorage.getItem('userName');
    const storedEmail = localStorage.getItem('userEmail');

    if (storedName) this.name = storedName;
    if (storedEmail) this.email = storedEmail;
  }

  logout() {
    localStorage.removeItem('isLoggedIn');
    localStorage.removeItem('userName');
    localStorage.removeItem('userEmail');

    // Go back to home and show Login/Signup again
    this.router.navigate(['/home']);
  }
}
