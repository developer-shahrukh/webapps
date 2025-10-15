package com.thinking.machines.debtors.dto;
public class ItemDTO
{
    public int code;
    public String name;
    public float cgst;
    public float sgst;
    public float igst;
    public  String unitOfMeasurements;

    public ItemDTO(int code, String name, float cgst, float sgst, float igst,String unitOfMeasurement) {
        this.code = code;
        this.name = name;
        this.cgst = cgst;
        this.sgst = sgst;
        this.igst = igst;
        this.unitOfMeasurement=unitOfMeasurement;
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

    public float getCgst() {
        return this.cgst;
    }

    public void setCgst(float cgst) {
        this.cgst = cgst;
    }

    public float getSgst() {
        return this.sgst;
    }

    public void setSgst(float sgst) {
        this.sgst = sgst;
    }

    public float getIgst() {
        return this.igst;
    }

    public void setIgst(float igst) {
        this.igst = igst;
    }

    public String getUnitOfMeasurements() {
        return this.unitOfMeasurements;
    }

    public void setUnitOfMeasurements(String unitOfMeasurements) {
        this.unitOfMeasurements = unitOfMeasurements;
    }
    
}