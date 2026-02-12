import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { ButtonModule } from 'primeng/button';
import { CardModule } from 'primeng/card';

@Component({
  selector: 'app-tap-to-vend',
  standalone: true,
  imports: [
    CommonModule,
    ButtonModule,
    CardModule
  ],
  templateUrl: './tap-to-vend.component.html',
  styleUrls: ['./tap-to-vend.component.scss']
})
export class TapToVendComponent implements OnInit {

  constructor(private router: Router) {}

  ngOnInit(): void {
  }

  vendItem(): void {
    // Navigate to dashboard or vend completion
    this.router.navigate(['/dashboard']);
  }

  goToDashboard(): void {
    this.router.navigate(['/dashboard']);
  }
}
