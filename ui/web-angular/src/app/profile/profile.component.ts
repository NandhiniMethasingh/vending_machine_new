import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-profile',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './profile.component.html',
  styleUrls: ['./profile.component.scss']
})
export class ProfileComponent {

  showContinueStep = true;
  showPasswordStep = false;
  showOtpStep = false;
  showNewUserIntroStep = false;

  userIdentifier: string = '';

  constructor(private router: Router) {}

  goToCreateAccount() {
    this.router.navigate(['/create-account']);
  }

  // -------------------------
  // IDENTIFIER TYPE (UNCHANGED)
  // -------------------------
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

  // -------------------------
  // DISPLAY VALUE (BUG FIX)
  // -------------------------
  get identifierDisplay(): string {
    if (!this.userIdentifier) {
      return 'IN +91';
    }

    if (this.identifierType === 'phone') {
      return `IN +91 ${this.userIdentifier}`;
    }

    // email
    return this.userIdentifier;
  }

  showLogin() {
    this.showContinueStep = true;
    this.showPasswordStep = false;
    this.showOtpStep = false;
    this.showNewUserIntroStep = false;
  }

  onContinue() {
    const userExists = false; // testing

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
}
