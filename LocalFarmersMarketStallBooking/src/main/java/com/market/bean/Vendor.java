package com.market.bean;

import jakarta.persistence.*;

@Entity
@Table(name = "VENDOR_TBL")
public class Vendor {

    @Id
    @Column(name = "VENDOR_ID", length = 10)
    private String vendorID;

    @Column(name = "VENDOR_NAME", length = 150, nullable = false)
    private String vendorName;

    @Column(name = "FARM_OR_SHOP_NAME", length = 150)
    private String farmOrShopName;

    @Column(name = "PRODUCT_CATEGORY", length = 50)
    private String productCategory;

    @Column(name = "MOBILE", length = 20)
    private String mobile;

    @Column(name = "EMAIL", length = 120)
    private String email;

    @Column(name = "CITY_OR_VILLAGE", length = 100)
    private String cityOrVillage;

    @Column(name = "STATUS", length = 20)
    private String status;

    // Getters & Setters
    public String getVendorID() {
        return vendorID;
    }
    public void setVendorID(String vendorID) {
        this.vendorID = vendorID;
    }
    public String getVendorName() {
        return vendorName;
    }
    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }
    public String getFarmOrShopName() {
        return farmOrShopName;
    }
    public void setFarmOrShopName(String farmOrShopName) {
        this.farmOrShopName = farmOrShopName;
    }
    public String getProductCategory() {
        return productCategory;
    }
    public void setProductCategory(String productCategory) {
        this.productCategory = productCategory;
    }
    public String getMobile() {
        return mobile;
    }
    public void setMobile(String mobile) {
        this.mobile = mobile;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getCityOrVillage() {
        return cityOrVillage;
    }
    public void setCityOrVillage(String cityOrVillage) {
        this.cityOrVillage = cityOrVillage;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}
