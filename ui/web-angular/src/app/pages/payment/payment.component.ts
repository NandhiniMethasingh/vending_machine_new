import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { CartService } from '../../services/cart.service';
import { PaymentService } from '../../services/payment.service';
import { OrderService, OrderCreateRequest, OrderItemRequest } from '../../services/order.service';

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
    private orderService: OrderService,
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
      // Create order after successful payment
      this.createOrderAfterPayment(paymentId);
    },
    error: () => {
      this.loading = false;
      this.router.navigate(['/payment']);
    }
  });
}

private createOrderAfterPayment(paymentId: string): void {
  const cart = this.cartService.getCartSnapshot();
  if (!cart) {
    this.error = 'Cart information not found';
    this.loading = false;
    return;
  }

  // Prepare order items
  const orderItems: OrderItemRequest[] = cart.items.map(item => ({
    itemId: parseInt(item.product.productId),
    itemStatus: 1, // Active
    unitPrice: Number(item.price),
    totalQuantity: item.quantity,
    totalAmount: Number(item.price) * item.quantity
  }));

  // Prepare order request
  const orderRequest: OrderCreateRequest = {
    sessionId: cart.sessionId,
    vmMchId: cart.machineId,
    cartId: cart.cartId || 0, // Provide default value if cartId is null
    paidStatus: 3, // Paid
    totalQuantity: cart.items.reduce((sum, item) => sum + item.quantity, 0),
    totalAmount: this.cartService.getTotal(),
    status: 2, // Paid
    paymentReference: paymentId,
    items: orderItems
  };

  this.orderService.createOrder(orderRequest).subscribe({
    next: (response: any) => {
      if (response?.data?.orderId) {

        this.orderService.setOrderId(response.data.orderId);
        // Store order information in cart service
        this.cartService.setOrderInfo(response.data.orderId, paymentId);
        
        // Clear cart items but keep order info
        this.cartService.clear(true);
        
        // Navigate to success page
        this.router.navigate(['/payment-success']);
      } else {
        this.error = 'Failed to create order';
        this.loading = false;
      }
    },
    error: (err) => {
      console.error('Order creation failed:', err);
      this.error = 'Failed to create order';
      this.loading = false;
    }
  });
}

}
