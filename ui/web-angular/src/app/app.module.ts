import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { ReactiveFormsModule } from '@angular/forms';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { AuthShellComponent } from './shared/ui/auth-shell/auth-shell.component';

@NgModule({
  // ✅ Remove them from declarations
  declarations: [],

  // ✅ Add them to imports instead
  imports: [
    BrowserModule,
    ReactiveFormsModule,
    AppRoutingModule,
    AppComponent,          // <- standalone component
    AuthShellComponent      // <- standalone component
  ],

  // ✅ Remove bootstrap
  // bootstrap: [AppComponent]  ❌ remove this
})
export class AppModule {}
