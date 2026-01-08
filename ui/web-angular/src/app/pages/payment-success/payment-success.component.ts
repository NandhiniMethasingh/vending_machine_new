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

    // 👉 here you will trigger vend hardware OR navigate to vending screen
    this.router.navigate(['/vend']);
  }
}
