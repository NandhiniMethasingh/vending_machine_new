package com.vending.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_code_list")
public class CodeList {

    @Id
    @Column(name = "cl_id")
    private Integer clId;

    @Column(name = "cl_group")
    private String clGroup;

    @Column(name = "cl_label")
    private String clLabel;

    @Column(name = "cl_status")
    private Integer clStatus;

    @Column(name = "cl_order")
    private Integer clOrder;

    @Column(name = "cl_value")
    private Integer clValue;

    // ---------- Getters ----------

    public Integer getClId() {
        return clId;
    }

    public String getClGroup() {
        return clGroup;
    }

    public String getClLabel() {
        return clLabel;
    }

    public Integer getClStatus() {
        return clStatus;
    }

    public Integer getClOrder() {
        return clOrder;
    }

    public Integer getClValue() {
        return clValue;
    }
}
