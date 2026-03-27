package com.vending.admin.service.impl.transactionimpl;



import com.vending.admin.dto.transactiondto.TransactionListDTO;
import com.vending.admin.repository.transactionrepo.TransactionListRepository;
import com.vending.admin.service.transactionservice.TransactionListService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionListServiceImpl implements TransactionListService {

    @Autowired
    private TransactionListRepository repository;

    @Override
    public Page<TransactionListDTO> getTransactions(
            String status,
            String method,
            String fromDate,
            String toDate,
            int page,
            int size) {

        Pageable pageable = PageRequest.of(page, size);

        Page<Object[]> result = repository.getTransactions(
                status, method, fromDate, toDate, pageable
        );

        List<TransactionListDTO> list = result.getContent().stream().map(row ->
                new TransactionListDTO(
                        (String) row[0],
                        (String) row[1],
                        (String) row[2],
                        (String) row[3],
                        (java.math.BigDecimal) row[4],
                        (String) row[5],
                        ((java.sql.Timestamp) row[6]).toLocalDateTime(),
                        ((Number) row[7]).intValue()
                )
        ).collect(Collectors.toList());

        return new PageImpl<>(list, pageable, result.getTotalElements());
    }
}