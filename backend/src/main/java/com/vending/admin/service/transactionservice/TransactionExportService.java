package com.vending.admin.service.transactionservice;

import com.vending.admin.dto.transactiondto.TransactionListDTO;


public interface TransactionExportService {

    byte[] exportTransactions(String status, String method);
}