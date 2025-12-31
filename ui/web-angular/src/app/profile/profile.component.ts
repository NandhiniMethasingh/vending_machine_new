import { Component, OnInit, Inject, PLATFORM_ID } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { isPlatformBrowser } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-profile',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './profile.component.html',
  styleUrls: ['./profile.component.scss']
})
export class ProfileComponent implements OnInit {

  // ===============================
  // EXISTING FLOW FLAGS (UNCHANGED)
  // ===============================
  showContinueStep = true;
  showPasswordStep = false;
  showOtpStep = false;
  showNewUserIntroStep = false;

  userIdentifier: string = '';

  // ===============================
  // NEW: PROFILE VIEW STATE
  // ===============================
  showProfileView = false;

  profileData: {
    username: string;
    mobile: string;
    email: string;
  } | null = null;

  constructor(private router: Router, @Inject(PLATFORM_ID) private platformId: Object) {}

  // ===============================
  // ON INIT: CHECK IF USER LOGGED IN
  // ===============================
  ngOnInit() {
    if (isPlatformBrowser(this.platformId)) {
      const storedUser = localStorage.getItem('userProfile');

      if (storedUser) {
        const user = JSON.parse(storedUser);

        this.profileData = user;
        this.userIdentifier = user.email || user.mobile;

        // Hide login/create flow
        this.showContinueStep = false;
        this.showPasswordStep = false;
        this.showOtpStep = false;
        this.showNewUserIntroStep = false;

        // Show profile
        this.showProfileView = true;
      }
    }
  }

  // ===============================
  // NAVIGATION
  // ===============================
  goToCreateAccount() {
    this.router.navigate(['/create-account']);
  }

  // ===============================
  // IDENTIFIER HELPERS (UNCHANGED)
  // ===============================
  get identifierType(): 'phone' | 'email' | 'none' {
    if (!this.userIdentifier) return 'none';

    if (this.userIdentifier.includes('@')) {
      return 'email';
    }

    if (/^\d+$/.test(this.userIdentifier)) {
      return 'phone';
    }

    return 'none';
  }

  get identifierDisplay(): string {
    if (!this.userIdentifier) {
      return 'IN +91';
    }

    if (this.identifierType === 'phone') {
      return `IN +91 ${this.userIdentifier}`;
    }

    return this.userIdentifier;
  }

  // ===============================
  // SHOW LOGIN FLOW
  // ===============================
  showLogin() {
    this.showProfileView = false;

    this.showContinueStep = true;
    this.showPasswordStep = false;
    this.showOtpStep = false;
    this.showNewUserIntroStep = false;
  }

  // ===============================
  // CONTINUE (CHECK USER)
  // ===============================
  onContinue() {
    const userExists = false; // later → backend API

    this.showContinueStep = false;
    this.showPasswordStep = false;
    this.showOtpStep = false;
    this.showNewUserIntroStep = false;

    if (userExists) {
      this.showPasswordStep = true;
    } else {
      this.showNewUserIntroStep = true;
    }
  }

  // ===============================
  // LOGOUT
  // ===============================
  logout() {
    if (isPlatformBrowser(this.platformId)) {
      localStorage.removeItem('userProfile');
    }

    this.profileData = null;
    this.showProfileView = false;

    this.showContinueStep = true;
  }
}
