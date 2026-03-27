package com.vending.admin.service.impl.productsimpl;

import com.vending.admin.dto.productsdto.AssignItemDTO;
import com.vending.admin.dto.productsdto.MachineLayoutDTO;
import com.vending.admin.dto.productsdto.RowLayoutDTO;

import com.vending.entity.VendingMachineRow;
import com.vending.entity.VmRowItem;
import com.vending.entity.VmRowStock;

import com.vending.repository.VendingMachineRowRepository;
import com.vending.repository.VmRowItemRepository;
import com.vending.repository.VmRowStockRepository;

import com.vending.admin.service.productsservice.MachineLayoutService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class MachineLayoutServiceImpl implements MachineLayoutService {

    @Autowired
    private VendingMachineRowRepository rowRepository;

    @Autowired
    private VmRowItemRepository rowItemRepository;

    @Autowired
    private VmRowStockRepository stockRepository;

    @Override
    public MachineLayoutDTO getMachineLayout(Integer machineId) {

        List<VendingMachineRow> rows =
                rowRepository.findByVmRowVmMchId(machineId);

        List<RowLayoutDTO> rowDTOList = new ArrayList<>();

        for (VendingMachineRow row : rows) {

            RowLayoutDTO dto = new RowLayoutDTO();

            dto.setRowId(row.getVmRowId());
            dto.setRowId(row.getVmRowNumber());
            dto.setCapacity(row.getVmRowMaxCapacity());

            Optional<VmRowItem> rowItem =
                    rowItemRepository.findById(row.getVmRowId());

            if (rowItem.isPresent()) {

                VmRowItem vmi = rowItem.get();

                dto.setItemId(vmi.getVmiItemId());
                dto.setItemName(vmi.getVmiItemId().toString()); // Placeholder, replace with actual item name retrieval

                Optional<VmRowStock> stock =
                        stockRepository.findByVmsVmiId(vmi.getVmiId());

                stock.ifPresent(vmRowStock ->
                        dto.setStock(vmRowStock.getVmsQuantity()));
            }

            rowDTOList.add(dto);
        }

        MachineLayoutDTO layout = new MachineLayoutDTO();
        layout.setMachineId(machineId);
        layout.setRows(rowDTOList);

        return layout;}


@Override
public void assignItemToRow(Integer machineId,
                            Integer rowId,
                            AssignItemDTO dto) {

    VendingMachineRow row = rowRepository.findById(rowId)
            .orElseThrow(() -> new RuntimeException("Row not found"));

    VmRowItem rowItem = new VmRowItem();

    rowItem.setVmiVmMchId(machineId);
    rowItem.setVmiRowId(row.getVmRowId());
    rowItem.setVmiItemId(dto.getItemId());
    rowItem.setVmiStatus(1);

    rowItemRepository.save(rowItem);
}
}