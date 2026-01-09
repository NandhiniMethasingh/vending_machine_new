export interface Machine {
  id: string;
  location: string;
  status: 'ACTIVE' | 'INACTIVE';
}
