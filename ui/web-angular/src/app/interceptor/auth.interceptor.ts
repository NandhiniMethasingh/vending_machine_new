import { HttpInterceptorFn } from '@angular/common/http';
import { environment } from '../../environment.development';

export const authInterceptor: HttpInterceptorFn = (req, next) => {

  const GUEST_API_PREFIX = `${environment.API_BASE_URL}/guest`;
  // 🚫 NEVER attach token to guest APIs
  if (req.url.startsWith(GUEST_API_PREFIX)) {
    return next(req);
  }

  const token = localStorage.getItem('JWT_TOKEN');

  if (token) {
    req = req.clone({
      setHeaders: {
        Authorization: `Bearer ${token}`
      }
    });
  }

  return next(req);
};

