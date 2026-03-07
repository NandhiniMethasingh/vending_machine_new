import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { CartService } from '../../services/cart.service';
import { OrderService } from '../../services/order.service';

@Component({
  selector: 'app-payment',
  templateUrl: './payment.component.html',
  styleUrls: ['./payment.component.scss']
})
export class PaymentComponent implements OnInit {

  orderId: string = '';
  totalAmount: number = 0;
  phoneNumber: string = '';

  loading = false;
  error: string | null = null;

  constructor(
    private cartService: CartService,
    private orderService: OrderService,
    private router: Router
  ) {}

ngOnInit(): void {

    // 🔥 Get Order ID from service
    this.orderId = this.orderService.getOrderId();

  // ✅ GET TOTAL FROM CART
  this.totalAmount = this.cartService.getTotal();

  if (this.totalAmount <= 0) {
    this.error = 'Cart is empty';
    return;
  }

  const cart = this.cartService.getCartSnapshot();
  if (!cart) {
    this.error = 'Cart not found';
    return;
  }

  // Prepare minimal order request (PENDING STATUS)
  const orderRequest = {
    sessionId: cart.sessionId,
    vmMchId: cart.machineId,
    cartId: cart.cartId || 0,
    paidStatus: 1, // 1 = Pending
    totalQuantity: cart.items.reduce((sum, item) => sum + item.quantity, 0),
    totalAmount: this.totalAmount,
    status: 1, // Pending
    paymentReference: undefined,
    items: cart.items.map(item => ({
      itemId: parseInt(item.product.productId),
      itemStatus: 1,
      unitPrice: Number(item.price),
      totalQuantity: item.quantity,
      totalAmount: Number(item.price) * item.quantity
    }))
  };

  this.orderService.createOrder(orderRequest).subscribe({
    next: (res: any) => {
      this.orderId = res?.data?.orderId;
    },
    error: () => {
      this.error = 'Failed to create order';
    }
  });

}

  // ✅ Restrict phone to 10 digits only
  onPhoneInput(event: any): void {
    let value = event.target.value.replace(/\D/g, '');
    if (value.length > 10) {
      value = value.slice(0, 10);
    }
    this.phoneNumber = value;
  }

  // ✅ Success Button
  paymentSuccess(): void {
    if (this.phoneNumber.length !== 10) {
      this.error = 'Enter valid 10 digit phone number';
    }

    console.log('Payment Success for Order:', this.orderId);

    // ✅ CLEAR CART HERE
    this.cartService.clear();
    localStorage.removeItem('CART_SESSION_ID');

    this.totalAmount = this.cartService.getTotal();
    this.router.navigateByUrl('/payment-success');
  }

  paymentFailure(): void {
    this.router.navigateByUrl('/payment-failed');
  }

}