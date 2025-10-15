package com.shahrukh.mansuri.dto;

public class ShopDTO 
{
    public int licenceNumber;
    public String name;

        public String type;
    public ShopDTO()
    {
        this.licenceNumber=0;
        this.name="";
        this.type="";
    }
    public int getLicenceNumber() {
        return this.licenceNumber;
    }

    public void setLicenceNumber(int licenceNumber) {
        this.licenceNumber = licenceNumber;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

}