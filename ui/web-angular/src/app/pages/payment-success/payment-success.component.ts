import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { VendingService } from '../../services/vending.service';
import { HttpClient } from '@angular/common/http';
import { CartService } from '../../services/cart.service';

@Component({
  selector: 'app-payment-success',
  templateUrl: './payment-success.component.html',
  styleUrls: ['./payment-success.component.scss']
})
export class PaymentSuccessComponent {

<<<<<<< HEAD
  constructor(private router: Router) {}

  tapToVend() {

    console.log("User tapped to vend");
    this.router.navigate(['/loading']);
     setTimeout(() => {
      this.router.navigate(['/vending-success']);
   }, 2000);
=======
  constructor(private router: Router, private vendingService: VendingService,
    private http: HttpClient,
    private cartService:CartService) {
>>>>>>> 8be485c057dbb98937ab16607fc42ff4162ec8b6
  }

tapToVend() {

  const cart = this.cartService.getCartSnapshot();

  if (!cart || cart.items.length === 0) {
    console.log('Cart is empty');
    return;
  }

  const vendPayload = cart.items.map(i => ({
    slot_id: Number(i.product.slotId),
    quantity: i.quantity
  }));

// const vendPayload = [
//   { slot_id: 3, quantity: 3 },
//   { slot_id: 4, quantity: 2 }
// ];

  
  this.vendingService.sendVendCommand(vendPayload)
    .subscribe({
      next: () => {
        console.log('Vend request sent');
        
      },
      error: err => {
        console.error('Vend failed', err);
      }
    });

    this.router.navigate(['/dashboard']);
}

}
