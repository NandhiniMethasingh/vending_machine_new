import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { AuthService } from '../services/auth.service';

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

  constructor(
    private router: Router,
    private authService: AuthService) {}

  ngOnInit() {
    // Get data saved during login
    const storedName = localStorage.getItem('userName');
    const storedEmail = localStorage.getItem('userEmail');

    if (storedName) this.name = storedName;
    if (storedEmail) this.email = storedEmail;
  }

logout() {
  this.authService.logout().subscribe(() => {
    // Clear local storage    localStorage.removeItem('JWT_TOKEN');
    localStorage.removeItem('userName');
    localStorage.removeItem('userEmail');
    localStorage.removeItem('isLoggedIn');
    this.router.navigate(['/home']);
  });
}

}
