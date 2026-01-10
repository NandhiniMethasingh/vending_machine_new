// API Response Models matching backend structure
export interface ApiResponse<T> {
  success: boolean;
  message: string;
  data: T;
  errorCode?: string;
  timestamp: string;
}

export interface VendingDashboardResponse {
  items: VendingDashboardItem[];
  machineId: number;
  message: string;
}

export interface VendingDashboardItem {
  itemId: number;
  itemName: string;
  itemDescription: string;
  itemImageUrl: string;
  itemCategory: number;
  quantity: number;
  price: number;
}
