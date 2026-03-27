package com.vending.admin.service.impl.transactionimpl;



import com.vending.admin.repository.transactionrepo.TransactionExportRepository;
import com.vending.admin.service.transactionservice.TransactionExportService;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class TransactionExportServiceImpl implements TransactionExportService {

    @Autowired
    private TransactionExportRepository repository;

    @Override
public byte[] exportTransactions(String status, String method) {

    List<Object[]> rows = repository.exportTransactions();

    StringBuilder sb = new StringBuilder();

    // Header
    sb.append("Txn ID,Machine,Location,Method,Amount,Status,Time\n");

    // Data
    for (Object[] row : rows) {

        sb.append(row[0]).append(",")
          .append(row[1]).append(",")
          .append(row[2]).append(",")
          .append(row[3]).append(",")
          .append(row[4]).append(",")
          .append(row[5]).append(",")
          .append(row[6])
          .append("\n");
    }

    return sb.toString().getBytes();
}
}
