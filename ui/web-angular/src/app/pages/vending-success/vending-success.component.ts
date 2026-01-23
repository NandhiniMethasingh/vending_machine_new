import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-vending-success',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './vending-success.component.html',
  styleUrls: ['./vending-success.component.scss'],
})
export class VendingSuccessComponent {}
