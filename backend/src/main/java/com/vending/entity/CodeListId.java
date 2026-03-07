package com.vending.entity;

import java.io.Serializable;
import java.util.Objects;

public class CodeListId implements Serializable {

    private Integer clId;
    private String clGroup;

    public CodeListId() {}

    public CodeListId(Integer clId, String clGroup) {
        this.clId = clId;
        this.clGroup = clGroup;
    }

    public Integer getClId() {
        return clId;
    }

    public String getClGroup() {
        return clGroup;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CodeListId that = (CodeListId) o;
        return Objects.equals(clId, that.clId) &&
               Objects.equals(clGroup, that.clGroup);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clId, clGroup);
    }
}