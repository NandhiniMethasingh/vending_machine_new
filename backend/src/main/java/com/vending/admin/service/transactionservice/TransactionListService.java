package com.vending.admin.service.transactionservice;



import com.vending.admin.dto.transactiondto.TransactionListDTO;
import org.springframework.data.domain.Page;

public interface TransactionListService {

    Page<TransactionListDTO> getTransactions(
            String status,
            String method,
            String fromDate,
            String toDate,
            int page,
            int size
    );
}