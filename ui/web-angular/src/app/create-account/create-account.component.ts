import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { CartService } from '../services/cart.service'; // ✅ make sure path is correct

@Component({
  selector: 'app-create-account',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './create-account.component.html',
  styleUrls: ['./create-account.component.scss']
})
export class CreateAccountComponent {

  // 🔹 Form Fields
  customerName = '';
  customerPhone = '';
  customerEmail = '';
  customerPassword = '';
  sessionId = '';

  // 🔹 UI State
  formSubmitted = false;
  accountCreated = false;
  createUser = true;
  showPassword: boolean = false;


  constructor(private router: Router, private cartService: CartService) {}

  // ✅ UPDATED CREATE ACCOUNT METHOD (YOUR NEW LOGIC)
  createAccount(): void {

    this.formSubmitted = true;

    // ✅ Validation
    const phoneValid = /^[0-9]{10}$/.test(this.customerPhone);
    const emailValid = /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(this.customerEmail);

    if (
      !this.customerName ||
      !phoneValid ||
      !emailValid ||
      !this.isValidPassword(this.customerPassword)
    ) {
      return;
    }

    console.log('Form values:', {
      name: this.customerName,
      email: this.customerEmail,
      phone: this.customerPhone,
      password: this.customerPassword
    });

    const payload = {
      name: this.customerName,
      email: this.customerEmail,
      phone: this.customerPhone,
      password: this.customerPassword,
      sessionId: this.sessionId
    };

    // ✅ API CALL (UNCHANGED)
    this.cartService.registerGuestCustomer(payload).subscribe({
      next: () => {

        console.log('✅ Customer saved successfully');

        // 🎉 SHOW SUCCESS MESSAGE FIRST
        this.accountCreated = true;

        // 🧹 Clear form fields
        this.customerName = '';
        this.customerEmail = '';
        this.customerPhone = '';
        this.customerPassword = '';
        this.formSubmitted = false;

        // ⏳ Wait before hiding form so message is visible
        setTimeout(() => {
          this.createUser = false;      // hide form AFTER message
          this.accountCreated = false;  // hide success message

          // 🔁 Navigate to home/dashboard after success
          this.router.navigate(['/home'], {
            state: { accountCreated: true }
          });
            this.createUser = false;
            this.router.navigate(['/home']);
                }, 3000);
      },

      error: (err) => {
        console.error('❌ Save failed', err);
        alert(err.error?.message || 'Registration failed');
      }
    });
  }

  // ⏭ Skip button logic
  skip(): void {
    this.createUser = false;
    this.router.navigate(['/home']);
  }

  togglePassword() {
    this.showPassword = !this.showPassword;
  }
  isValidPassword(password: string | null | undefined): boolean {
  if (!password) return false;

  const hasUpper = /[A-Z]/.test(password);
  const hasLower = /[a-z]/.test(password);
  const hasSpecial = /[@#$%^&*]/.test(password);

  return hasUpper && hasLower && hasSpecial;
}

}
