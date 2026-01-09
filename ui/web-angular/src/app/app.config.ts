import { ApplicationConfig } from '@angular/core';
import { provideRouter } from '@angular/router';
import { routes } from './app.routes';
import { provideHttpClient, withInterceptors, withFetch } from '@angular/common/http';

// ✅ ADD THIS
import { provideAnimations } from '@angular/platform-browser/animations';
import { errorInterceptor } from './interceptors/error.interceptor';
import { MessageService } from 'primeng/api';

// ✅ ADDED — internal flag
let _isOtpVerified = false;

// ✅ ADDED — getter
export function isOtpVerified() {
  return _isOtpVerified;
}

// ✅ ADDED — setter
export function setIsOtpVerified(value: boolean) {
  _isOtpVerified = value;
}

export const appConfig: ApplicationConfig = {
  providers: [
    provideRouter(routes),
    provideHttpClient(
      withInterceptors([errorInterceptor]),
      withFetch()
    ),
    MessageService,

    // ✅ ADDED — required for PrimeNG Dialog to show
    provideAnimations()
  ]
};
