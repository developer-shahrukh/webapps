package com.thinking.machines.debtors.dto;
public class UnitOfMeasurementDTO
{
    public int code;
    public String name;
    public UnitOfMeasurementDTO()
    {
        code=0;
        name="";
    }

    public int getCode() {
        return this.code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }
}