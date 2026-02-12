import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { VendingService } from '../../services/vending.service';
import { DispenseService } from '../../services/dispense.service';
import { OrderService } from '../../services/order.service';
import { HttpClient } from '@angular/common/http';
import { CartService } from '../../services/cart.service';

@Component({
  selector: 'app-payment-success',
  templateUrl: './payment-success.component.html',
  styleUrls: ['./payment-success.component.scss']
})
export class PaymentSuccessComponent {

  constructor(private router: Router, private vendingService: VendingService,
    private dispenseService: DispenseService,
    private orderService: OrderService,
    private http: HttpClient,
    private cartService: CartService) {

  }
tapToVend() {

  const orderId = this.orderService.getOrderId();
  const cart = this.cartService.getCartSnapshot();

  console.log('orderId is', orderId);

  // ---------- NEW FLOW (Dispense API) ----------
  if (orderId && cart?.paymentReference) {

    const dispensePayload = {
      sessionId: cart.sessionId!,
      orderId: orderId,
      vmMchId: cart.machineId,
      paymentReference: cart.paymentReference!
    };

    console.log('Sending dispense request:', dispensePayload);

    this.dispenseService.sendDispenseRequest(dispensePayload)
      .subscribe({
        next: () => this.router.navigate(['/vending-success']),
        error: () => this.router.navigate(['/dashboard'])
      });

    return;
  }

  // ---------- FALLBACK → FETCH ITEMS FROM ORDER ----------
  if (!orderId) {
    console.log('No orderId available');
    this.router.navigate(['/dashboard']);
    return;
  }

  this.orderService.getOrderById(orderId).subscribe({

    next: (res: any) => {

      const order = res?.data;

      console.log('order response data',res?.data);

      if (!order?.items || order.items.length === 0) {
        console.log('No items in order');
        this.router.navigate(['/dashboard']);
        return;
      }

      const vendPayload = order.items.map((i: any) => ({
  slot_id: Number(i.slotId),
  quantity: i.totalQuantity
}));


      this.vendingService.sendVendCommand(
        vendPayload,
        order.vmMchId.toString()
      ).subscribe({
        next: () => {
          console.log('Vend sent using order items');
          this.router.navigate(['/vending-success']);
        },
        error: (err: any) => {
          console.error('Vend failed', err);
          this.router.navigate(['/dashboard']);
        }
      });

    },

    error: (err: any) => {
      console.error('Failed fetching order', err);
      this.router.navigate(['/dashboard']);
    }

  });
}


}