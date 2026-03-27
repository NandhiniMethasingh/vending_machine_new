package com.vending.admin.service.transactionservice;



import java.util.List;

import com.vending.admin.dto.transactiondto.RefundHistoryDTO;
import com.vending.admin.dto.transactiondto.RefundRequestDTO;
import com.vending.admin.dto.transactiondto.RefundResponseDTO;
import com.vending.admin.dto.transactiondto.TransactionDashboardDTO;
import com.vending.admin.dto.transactiondto.TransactionDetailsDTO;
import com.vending.admin.dto.transactiondto.TransactionIssueDTO;
import com.vending.admin.dto.transactiondto.TransactionLedgerDTO;

public interface TransactionService {

    TransactionDashboardDTO getDashboardMetrics();
    List<TransactionLedgerDTO> getLedger(String machine, String payment, String status);

    TransactionDetailsDTO getTransactionDetails(Integer transactionId);
    List<TransactionIssueDTO> getTransactionIssues(String status);

    RefundResponseDTO processRefund(RefundRequestDTO request);

    List<RefundHistoryDTO> getRefundHistory();

}
