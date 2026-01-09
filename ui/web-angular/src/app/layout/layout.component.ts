import { Component, ViewChild, AfterViewInit } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-layout',
  templateUrl: './layout.component.html',
  standalone: true,
  imports: [RouterOutlet, CommonModule, RouterModule],
  styleUrls: ['./layout.component.scss']
})
export class AppLayoutComponent implements AfterViewInit {

  sidebarOpen = false;

  toggleSidebar() {
    this.sidebarOpen = !this.sidebarOpen;
  }

  // 🔹 ADD THIS
  ngAfterViewInit(): void {
    setTimeout(() => {
    }, 0);
  }
}
