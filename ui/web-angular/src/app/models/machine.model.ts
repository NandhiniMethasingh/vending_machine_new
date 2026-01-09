export interface Machine {
  id: string;
  name: string;
  serial: string;
  location: string;
  status: 'ACTIVE' | 'INACTIVE';
}
