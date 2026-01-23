package com.vending.service;

import com.vending.dto.CodeListDto;
import com.vending.entity.CodeList;
import com.vending.repository.CodeListRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CodeListService {

    private final CodeListRepository repository;

    public CodeListService(CodeListRepository repository) {
        this.repository = repository;
    }

    public List<CodeListDto> getActiveByGroup(String group) {
        return repository
                .findByClGroupAndClStatusOrderByClOrder(group, 1)
                .stream()
                .map(this::toDto)
                .toList();
    }

    public Integer getValueByLabel(String group, String label) {
        return repository
                .findByClGroupAndClLabelAndClStatus(group, label, 1)
                .map(CodeList::getClValue)
                .orElseThrow(() ->
                        new IllegalStateException(
                                "Code not found: " + group + " / " + label
                        ));
    }

    public String getLabelByValue(String group, Integer value) {
        return repository
                .findByClGroupAndClValueAndClStatus(group, value, 1)
                .map(CodeList::getClLabel)
                .orElseThrow(() ->
                        new IllegalStateException(
                                "Code not found: " + group + " / value=" + value
                        ));
    }

    private CodeListDto toDto(CodeList c) {
        return new CodeListDto(
                c.getClId(),
                c.getClGroup(),
                c.getClLabel(),
                c.getClValue()
        );
    }
}
