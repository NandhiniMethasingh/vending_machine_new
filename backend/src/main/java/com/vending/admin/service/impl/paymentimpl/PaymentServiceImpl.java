package com.vending.admin.service.impl.paymentimpl;





import com.vending.admin.dto.paymentdto.PaymentListDTO;
import com.vending.admin.repository.paymentrepo.Adminpaymentrepository; 
import com.vending.admin.service.paymentservice.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.vending.admin.repository.paymentrepo.Adminpaymentrepository;
import org.springframework.beans.factory.annotation.Qualifier;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
@Qualifier("adminPaymentRepository")
private Adminpaymentrepository paymentRepository;

    @Override
    public List<PaymentListDTO> getPayments() {

        List<Object[]> rows = paymentRepository.fetchPaymentList();
        List<PaymentListDTO> list = new ArrayList<>();

        for (Object[] row : rows) {

            PaymentListDTO dto = new PaymentListDTO();

            dto.setPayoutId((String) row[0]);
            dto.setPeriod((String) row[1]);

            dto.setGross(row[2] != null ? (BigDecimal) row[2] : BigDecimal.ZERO);
            dto.setFees(row[3] != null ? (BigDecimal) row[3] : BigDecimal.ZERO);
            dto.setNet(row[4] != null ? (BigDecimal) row[4] : BigDecimal.ZERO);

            dto.setStatus(row[5] != null ? (String) row[5] : "UNKNOWN");

            list.add(dto);
        }

        return list;
    }
}