// import { Component } from '@angular/core';
// import { Router } from '@angular/router';
// import { VendingService } from '../../services/vending.service';
// import { DispenseService } from '../../services/dispense.service';
// import { OrderService } from '../../services/order.service';
// import { HttpClient } from '@angular/common/http';
// import { CartService } from '../../services/cart.service';

// @Component({
//   selector: 'app-payment-success',
//   templateUrl: './payment-success.component.html',
//   styleUrls: ['./payment-success.component.scss']
// })
// export class PaymentSuccessComponent {

//   isVendingStarted = false;
//   vendQueue: any[] = [];
//   currentVendIndex = 0;
//   isProcessing = false;
//   isVendUIRunning = false;

//   constructor(
//     private router: Router,
//     private vendingService: VendingService,
//     private dispenseService: DispenseService,
//     private orderService: OrderService,
//     private http: HttpClient,
//     private cartService: CartService
//   ) {}

//   // 🔹 UI MACHINE SIMULATION
//   simulateMachineVend(orderItems: any[], onFinish: () => void) {

//     this.isVendUIRunning = true;

//     this.vendQueue = orderItems.map((i: any) => ({
//       name: i.productName,
//       quantity: i.totalQuantity,
//       checked: false
//     }));

//     this.isVendingStarted = true;

//     let index = 0;

//     const vendInterval = setInterval(() => {

//       if (index < this.vendQueue.length) {

//         this.vendQueue[index].checked = true;

//         setTimeout(() => {
//           this.vendQueue.splice(index, 1);
//         }, 600);

//         index++;

//       } else {

//         clearInterval(vendInterval);

//         this.isVendUIRunning = false;

//         onFinish();
//       }

//     }, 1200);
//   }

//   tapToVend() {

//     const orderId = this.orderService.getOrderId();
//     const cart = this.cartService.getCartSnapshot();

//     console.log('orderId is', orderId);

//     // ---------- NEW FLOW (Dispense API) ----------
//     if (orderId && cart?.paymentReference) {

//       const dispensePayload = {
//         sessionId: cart.sessionId!,
//         orderId: orderId,
//         vmMchId: cart.machineId,
//         paymentReference: cart.paymentReference!
//       };

//       console.log('Sending dispense request:', dispensePayload);

//       this.dispenseService.sendDispenseRequest(dispensePayload)
//         .subscribe({
//           next: () => {

//             this.orderService.getOrderById(orderId).subscribe(res => {

//               const orderItems = res?.data?.items || [];

//               // 🔹 UI Simulation instead of real machine feedback
//               this.simulateMachineVend(orderItems, () => {

//                 this.cartService.reduceStockAfterVendFromOrder(orderItems);
//                 this.cartService.clear(true);

//                 setTimeout(() => {
//                   if (!this.isVendUIRunning) {
//                     this.router.navigate(['/vending-success']);
//                   }
//                 }, 500);

//               });

//             });

//           },
//           error: () => {
//               if (!this.isVendUIRunning) {
//                 this.router.navigate(['/dashboard']);
//               }
//           }
//         });

//       return;
//     }

//     // ---------- FALLBACK → FETCH ITEMS FROM ORDER ----------
//     if (!orderId) {
//       console.log('No orderId available');
//       if (!this.isVendUIRunning) {
//         this.router.navigate(['/dashboard']);
//       }
//       return;
//     }

//     this.orderService.getOrderById(orderId).subscribe({

//       next: (res: any) => {

//         const order = res?.data;

//         console.log('order response data', res?.data);

//         if (!order?.items || order.items.length === 0) {
//           console.log('No items in order');
//           if (!this.isVendUIRunning) {
//             this.router.navigate(['/dashboard']);
//           }
//           return;
//         }

//         const vendPayload = order.items.map((i: any) => ({
//           slot_id: Number(i.slotId),
//           quantity: i.totalQuantity
//         }));

//         // this.vendingService.sendVendCommand(
//         //   vendPayload,
//         //   order.vmMchId.toString()
//         // ).subscribe({
//         //   next: () => {

//         //     // 🔹 UI Simulation instead of real machine feedback
//         //     this.simulateMachineVend(order.items, () => {

//         //       this.cartService.clear(true);
//         //       this.router.navigate(['/vending-success']);

//         //     });

//         //   },
//         this.vendingService.sendVendCommand(
//   vendPayload,
//   order.vmMchId.toString(),
//   orderId
// ).subscribe({

//   next: () => {

//     // UI vending simulation
//     this.simulateMachineVend(order.items, () => {

//       this.cartService.clear(true);
//       this.router.navigate(['/vending-success']);

//     });

//   },

//   error: (err: any) => {

//     console.error('Vend failed', err);

//     if (!this.isVendUIRunning) {
//       this.router.navigate(['/dashboard']);
//     }

//   }

// });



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

  isVendingStarted = false;
  vendQueue: any[] = [];
  currentVendIndex = 0;
  isProcessing = false;
  isVendUIRunning = false;

  constructor(
    private router: Router,
    private vendingService: VendingService,
    private dispenseService: DispenseService,
    private orderService: OrderService,
    private http: HttpClient,
    private cartService: CartService
  ) {}

  // 🔹 UI MACHINE SIMULATION
  simulateMachineVend(orderItems: any[], onFinish: () => void) {

    this.isVendUIRunning = true;

    this.vendQueue = orderItems.map((i: any) => ({
      name: i.productName,
      quantity: i.totalQuantity,
      checked: false
    }));

    this.isVendingStarted = true;

    let index = 0;

    const vendInterval = setInterval(() => {

      if (index < this.vendQueue.length) {

        this.vendQueue[index].checked = true;

        setTimeout(() => {
          this.vendQueue.splice(index, 1);
        }, 600);

        index++;

      } else {

        clearInterval(vendInterval);
        this.isVendUIRunning = false;
        onFinish();

      }

    }, 1200);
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

          next: () => {

            this.orderService.getOrderById(orderId).subscribe(res => {

              const orderItems = res?.data?.items || [];

              // UI simulation
              this.simulateMachineVend(orderItems, () => {

                this.cartService.reduceStockAfterVendFromOrder(orderItems);
                this.cartService.clear(true);

                setTimeout(() => {
                  if (!this.isVendUIRunning) {
                    this.router.navigate(['/vending-success']);
                  }
                }, 500);

              });

            });

          },

          error: () => {

            if (!this.isVendUIRunning) {
              this.router.navigate(['/dashboard']);
            }

          }

        });

      return;
    }

    // ---------- FALLBACK FLOW (Direct Vend API) ----------

    if (!orderId) {
      console.log('No orderId available');

      if (!this.isVendUIRunning) {
        this.router.navigate(['/dashboard']);
      }

      return;
    }

    this.orderService.getOrderById(orderId).subscribe({

      next: (res: any) => {

        const order = res?.data;

        console.log('order response data', order);

        if (!order?.items || order.items.length === 0) {

          console.log('No items in order');

          if (!this.isVendUIRunning) {
            this.router.navigate(['/dashboard']);
          }

          return;
        }

        const vendPayload = order.items.map((i: any) => ({
          slot_id: Number(i.slotId),
          quantity: i.totalQuantity
        }));

        this.vendingService.sendVendCommand(
          vendPayload,
          order.vmMchId.toString(),
          orderId
        ).subscribe({

          next: () => {

            // UI simulation
            this.simulateMachineVend(order.items, () => {

              this.cartService.clear(true);
              this.router.navigate(['/vending-success']);

            });

          },

          error: (err: any) => {

            console.error('Vend failed', err);

            if (!this.isVendUIRunning) {
              this.router.navigate(['/dashboard']);
            }

          }

        });

      },

      error: (err: any) => {

        console.error('Failed fetching order', err);

        if (!this.isVendUIRunning) {
          this.router.navigate(['/dashboard']);
        }

      }

    });

  }

}
      