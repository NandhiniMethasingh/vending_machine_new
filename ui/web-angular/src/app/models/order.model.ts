export interface OrderItemRequest {
  itemId: number;
  itemStatus: number;
  unitPrice: number;
  totalQuantity: number;
  totalAmount: number;
}

export interface OrderCreateRequest {
  sessionId: string;
  vmMchId: number;
  cartId: number;
  paidStatus: number;
  status: number;
  paymentReference: string;
  totalQuantity: number;
  totalAmount: number;
  items: OrderItemRequest[];
}
