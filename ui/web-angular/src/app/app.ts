import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterOutlet } from '@angular/router';

import { PanelMenuModule } from 'primeng/panelmenu';
import { ButtonModule } from 'primeng/button';
import { AvatarModule } from 'primeng/avatar';
import { MenuItem } from 'primeng/api';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, RouterOutlet, PanelMenuModule, ButtonModule, AvatarModule],
  templateUrl: './app.html',
  styleUrls: ['./app.scss']
})
export class AppComponent {
  menuItems: MenuItem[] = [
    {
      label: 'Main',
      items: [
        {
          label: 'Dashboard',
          icon: 'pi pi-home',
          routerLink: ['/dashboard']
        }
        // add more pages later
      ]
    },
    {
      label: 'Management',
      items: [
        {
          label: 'Machines',
          icon: 'pi pi-sitemap',
          routerLink: ['/dashboard'] // placeholder
        },
        {
          label: 'Products',
          icon: 'pi pi-box',
          routerLink: ['/dashboard'] // placeholder
        }
      ]
    }
  ];
}
