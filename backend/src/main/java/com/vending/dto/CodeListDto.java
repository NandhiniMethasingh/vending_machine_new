package com.vending.dto;

public class CodeListDto {

    private Integer id;       
    private String group;     
    private String label;     
    private Integer value;    

    public CodeListDto(
            Integer id,
            String group,
            String label,
            Integer value
    ) {
        this.id = id;
        this.group = group;
        this.label = label;
        this.value = value;
    }

    public Integer getId() {
        return id;
    }

    public String getGroup() {
        return group;
    }

    public String getLabel() {
        return label;
    }

    public Integer getValue() {
        return value;
    }
}
