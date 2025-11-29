export interface User {
  id: string;
  name: string;
  email: string;
  token?: string;
}

export interface AuthResponse {
  // Direct response properties (like Flutter expects)
  id?: string;
  name?: string;
  email?: string;
  token?: string;
  
  // Wrapped response properties
  success?: boolean;
  data?: User;
  user?: User;
  message?: string;
  error?: string;
}
