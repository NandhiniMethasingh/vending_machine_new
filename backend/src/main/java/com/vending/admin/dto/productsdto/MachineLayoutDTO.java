package com.vending.admin.dto.productsdto;



import java.util.List;

public class MachineLayoutDTO {

    private Integer machineId;
    private List<RowLayoutDTO> rows;

    public MachineLayoutDTO() {
    }

    public Integer getMachineId() {
        return machineId;
    }

    public void setMachineId(Integer machineId) {
        this.machineId = machineId;
    }

    public List<RowLayoutDTO> getRows() {
        return rows;
    }

    public void setRows(List<RowLayoutDTO> rows) {
        this.rows = rows;
    }
}
    

