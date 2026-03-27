package com.vending.admin.service.paymentservice;



import com.vending.admin.dto.paymentdto.PaymentListDTO;
import java.util.List;

public interface PaymentService {

    List<PaymentListDTO> getPayments();
}