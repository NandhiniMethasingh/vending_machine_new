import { Component } from '@angular/core';
import { Router } from '@angular/router';

@Component({
  selector: 'app-payment-success',
  templateUrl: './payment-success.component.html',
  styleUrls: ['./payment-success.component.scss']
})
export class PaymentSuccessComponent {

  constructor(private router: Router) {}

  tapToVend() {

    console.log("User tapped to vend");
    this.router.navigate(['/loading']);
     setTimeout(() => {
      this.router.navigate(['/vending-success']);
   }, 2000);
  }
}
