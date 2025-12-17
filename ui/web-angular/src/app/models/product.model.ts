import { Machine } from './machine.model';

export interface Product {
  slotId: string;
  productId: string;
  name: string;
  price: number;
  stock: number;
  image: string;
  quantity?: number; 
}


export interface SelectedItem {
  product: Product;
  quantity: number;
  slotId: string;
  price: number;
  name: string;
  image: string;
}

export interface VendingDashboardDto {
  machine: Machine;
  products: Product[];
}
