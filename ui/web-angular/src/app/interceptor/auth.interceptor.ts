import { HttpInterceptorFn } from '@angular/common/http';

export const authInterceptor: HttpInterceptorFn = (req, next) => {

  // 🚫 NEVER attach token to guest APIs
  if (req.url.startsWith('http://localhost:8080/api/v1/guest')) {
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

