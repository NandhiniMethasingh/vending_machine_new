import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { CartService } from '../../services/cart.service';
import { PaymentService } from '../../services/payment.service';

@Component({
  selector: 'app-payment',
  templateUrl: './payment.component.html',
  styleUrls: ['./payment.component.scss']
})
export class PaymentComponent {

  loading = false;
  error: string | null = null;

  constructor(
    private cartService: CartService,
    private paymentService: PaymentService,
    private router: Router
  ) {}

  // ✅ Expose total safely to template
getTotal(): number {
  return this.cartService.getTotal();
}
ngOnInit(): void {
  this.loading = false; // FORCE RESET
}

payNow(): void {
  this.loading = true;
  this.error = null;

  const amount = this.cartService.getTotal();

  if (amount <= 0) {
    this.error = 'Cart is empty';
    this.loading = false;
    return;
  }

  // ✅ STEP 1: Go to loading page
  this.router.navigate(['/payment-loading']); // or whatever your loading route is

  // ✅ STEP 2: Call backend
  this.paymentService.initiatePayment(amount).subscribe({
    next: (res: any) => {
      const paymentId = res?.data?.paymentId;

      if (!paymentId) {
        this.loading = false;
        this.router.navigate(['/payment']); // back to payment
        return;
      }

      this.confirmPayment(paymentId);
    },
    error: () => {
      this.loading = false;
      this.router.navigate(['/payment']);
    }
  });
}
private confirmPayment(paymentId: string): void {
  this.paymentService.confirmPayment(paymentId).subscribe({
    next: () => {
      this.cartService.clear();

      // ✅ STEP 3: Go to success page
      this.router.navigate(['/payment-success']);
    },
    error: () => {
      this.loading = false;
      this.router.navigate(['/payment']);
    }
  });
}

}
