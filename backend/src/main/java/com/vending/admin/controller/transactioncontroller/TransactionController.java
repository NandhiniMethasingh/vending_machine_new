package com.vending.admin.controller.transactioncontroller;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

import com.vending.admin.service.transactionservice.TransactionExportService;

import com.vending.admin.dto.transactiondto.RefundHistoryDTO;
import com.vending.admin.dto.transactiondto.RefundRequestDTO;
import com.vending.admin.dto.transactiondto.RefundResponseDTO;
import com.vending.admin.dto.transactiondto.TransactionDashboardDTO;
import com.vending.admin.dto.transactiondto.TransactionDetailsDTO;
import com.vending.admin.dto.transactiondto.TransactionIssueDTO;
import com.vending.admin.dto.transactiondto.TransactionLedgerDTO;
import com.vending.admin.dto.transactiondto.TransactionListDTO;
import com.vending.admin.service.transactionservice.TransactionListService;
import com.vending.admin.service.transactionservice.TransactionService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/admin/transactions")
public class TransactionController {

    @Autowired
    private TransactionService service;

    @GetMapping("/dashboard")
    public TransactionDashboardDTO getDashboardMetrics() {
        return service.getDashboardMetrics();
    }

    @GetMapping("/ledger")
public List<TransactionLedgerDTO> getLedger(
        @RequestParam(required = false) String machine,
        @RequestParam(required = false) String payment,
        @RequestParam(required = false) String status) {

    return service.getLedger(machine, payment, status);
}

@GetMapping("/{transactionId}")
    public TransactionDetailsDTO getTransactionDetails(
            @PathVariable Integer transactionId) {

        return service.getTransactionDetails(transactionId);
    }

    @GetMapping("/issues")
public List<TransactionIssueDTO> getTransactionIssues(
        @RequestParam String status) {

    return service.getTransactionIssues(status);
}

@PostMapping("/refund")
public RefundResponseDTO processRefund(@RequestBody RefundRequestDTO request) {
    return service.processRefund(request);
}
@GetMapping("/refunds/history")
public List<RefundHistoryDTO> getRefundHistory() {
    return service.getRefundHistory();
}

@Autowired
private TransactionListService transactionListService;

@GetMapping("/list")
public Page<TransactionListDTO> getTransactions(
        @RequestParam(required = false) String status,
        @RequestParam(required = false) String method,
        @RequestParam(required = false) String fromDate,
        @RequestParam(required = false) String toDate,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

    return transactionListService.getTransactions(
            status, method, fromDate, toDate, page, size
    );
}

@Autowired
private TransactionExportService exportService;

@GetMapping("/export")
public ResponseEntity<byte[]> exportTransactions(
        @RequestParam(required = false) String status,
        @RequestParam(required = false) String method) {

    
    byte[] data = exportService.exportTransactions(status, method);

    return ResponseEntity.ok()
            .header("Content-Disposition", "attachment; filename=transactions.csv")
            .header("Content-Type", "text/csv")
            .body(data);
}
}