import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-layout',
  templateUrl: './layout.component.html',
  standalone: true,
  imports: [RouterOutlet, CommonModule ],
  styleUrls: ['./layout.component.scss']
})
export class AppLayoutComponent {
  sidebarOpen = false;
    toggleSidebar() {
    this.sidebarOpen = !this.sidebarOpen;
}
}
