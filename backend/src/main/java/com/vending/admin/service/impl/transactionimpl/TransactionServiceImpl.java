package com.vending.admin.service.impl.transactionimpl;



import com.vending.admin.dto.transactiondto.RefundHistoryDTO;
import com.vending.admin.dto.transactiondto.RefundRequestDTO;
import com.vending.admin.dto.transactiondto.RefundResponseDTO;
import com.vending.admin.dto.transactiondto.TransactionDashboardDTO;
import com.vending.admin.dto.transactiondto.TransactionDetailsDTO;
import com.vending.admin.dto.transactiondto.TransactionIssueDTO;
import com.vending.admin.dto.transactiondto.TransactionLedgerDTO;
import com.vending.admin.repository.transactionrepo.TransactionRepository;
import com.vending.admin.service.transactionservice.TransactionService;

import jakarta.transaction.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransactionServiceImpl implements TransactionService {

    @Autowired
    private TransactionRepository repository;

    @Override
    public TransactionDashboardDTO getDashboardMetrics() {
        return repository.getDashboardMetrics();
    }

    @Override
public List<TransactionLedgerDTO> getLedger(String machine, String payment, String status) {

    List<Object[]> rows = repository.getLedger(machine, payment, status);

    List<TransactionLedgerDTO> list = new ArrayList<>();

    for (Object[] row : rows) {

        list.add(new TransactionLedgerDTO(
                ((Number) row[0]).intValue(),
                (String) row[1],
                (String) row[2], // product name
                (String) row[3], // image
                (String) row[4],
                (BigDecimal) row[5],
                (String) row[6],
                ((java.sql.Timestamp) row[7]).toLocalDateTime()
        ));
    }

    return list;
}

     @Override
    public TransactionDetailsDTO getTransactionDetails(Integer transactionId) {
        return repository.getTransactionDetails(transactionId);
    }

     @Override
    public List<TransactionIssueDTO> getTransactionIssues(String status) {
        return repository.getTransactionIssues(status);
    }

    @Override
    @Transactional
    public RefundResponseDTO processRefund(RefundRequestDTO request) {

        repository.processRefund(request.getPaymentId(), request.getRefundAmount());

        return new RefundResponseDTO(
                request.getPaymentId(),
                request.getRefundAmount(),
                "REFUND_INITIATED",
                "Refund initiated successfully"
        );
    }
    @Override
public List<RefundHistoryDTO> getRefundHistory() {
    return repository.getRefundHistory();
}
}