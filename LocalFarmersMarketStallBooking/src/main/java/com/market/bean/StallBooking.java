package com.market.bean;

import java.math.BigDecimal;
import java.sql.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "STALL_BOOKING_TBL")
@SequenceGenerator(
    name = "stall_seq",
    sequenceName = "STALL_BOOKING_SEQ",
    allocationSize = 1
)
public class StallBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "stall_seq")
    @Column(name = "BOOKING_ID")
    private int bookingID;

    @Column(name = "VENDOR_ID", length = 10, nullable = false)
    private String vendorID;

    @Column(name = "MARKET_DATE", nullable = false)
    private Date marketDate;

    @Column(name = "STALL_NO", length = 10, nullable = false)
    private String stallNo;

    @Column(name = "ZONE", length = 20)
    private String zone;

    @Column(name = "TIME_SLOT", length = 20)
    private String timeSlot;

    @Column(name = "BOOKING_DATE")
    private Date bookingDate;

    @Column(name = "STALL_FEE", precision = 10, scale = 2)
    private BigDecimal stallFee;

    @Column(name = "PAYMENT_STATUS", length = 20)
    private String paymentStatus;

    @Column(name = "TOTAL_SALES_VALUE", precision = 12, scale = 2)
    private BigDecimal totalSalesValue;

    @Column(name = "SALES_NOTES", length = 400)
    private String salesNotes;

    @Column(name = "BOOKING_STATUS", length = 20)
    private String bookingStatus;

    // Getters & Setters
    public int getBookingID() {
        return bookingID;
    }
    public void setBookingID(int bookingID) {
        this.bookingID = bookingID;
    }
    public String getVendorID() {
        return vendorID;
    }
    public void setVendorID(String vendorID) {
        this.vendorID = vendorID;
    }
    public Date getMarketDate() {
        return marketDate;
    }
    public void setMarketDate(Date marketDate) {
        this.marketDate = marketDate;
    }
    public String getStallNo() {
        return stallNo;
    }
    public void setStallNo(String stallNo) {
        this.stallNo = stallNo;
    }
    public String getZone() {
        return zone;
    }
    public void setZone(String zone) {
        this.zone = zone;
    }
    public String getTimeSlot() {
        return timeSlot;
    }
    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }
    public Date getBookingDate() {
        return bookingDate;
    }
    public void setBookingDate(Date bookingDate) {
        this.bookingDate = bookingDate;
    }
    public BigDecimal getStallFee() {
        return stallFee;
    }
    public void setStallFee(BigDecimal stallFee) {
        this.stallFee = stallFee;
    }
    public String getPaymentStatus() {
        return paymentStatus;
    }
    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
    public BigDecimal getTotalSalesValue() {
        return totalSalesValue;
    }
    public void setTotalSalesValue(BigDecimal totalSalesValue) {
        this.totalSalesValue = totalSalesValue;
    }
    public String getSalesNotes() {
        return salesNotes;
    }
    public void setSalesNotes(String salesNotes) {
        this.salesNotes = salesNotes;
    }
    public String getBookingStatus() {
        return bookingStatus;
    }
    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }
}
