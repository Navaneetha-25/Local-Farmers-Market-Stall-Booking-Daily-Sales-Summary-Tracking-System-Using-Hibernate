package com.market.service;

import java.math.BigDecimal;

import com.market.bean.StallBooking;
import com.market.bean.Vendor;
import com.market.dao.StallBookingDAO;
import com.market.dao.VendorDAO;
import com.market.util.ActiveBookingExistException;
import com.market.util.BookingConflictException;
import com.market.util.ValidationException;

public class MarketService {

    private StallBookingDAO bookingDAO = new StallBookingDAO();
    private VendorDAO vendorDAO = new VendorDAO();

    public boolean registerNewVendor(Vendor vendor) {
        try {
            if (vendor == null ||
                vendor.getVendorID() == null || vendor.getVendorID().trim().isEmpty() ||
                vendor.getVendorName() == null || vendor.getVendorName().trim().isEmpty() ||
                vendor.getFarmOrShopName() == null || vendor.getFarmOrShopName().trim().isEmpty() ||
                vendor.getProductCategory() == null || vendor.getProductCategory().trim().isEmpty() ||
                vendor.getMobile() == null || vendor.getMobile().trim().isEmpty()) {

                throw new ValidationException("Required fields missing");
            }

            if (!vendor.getMobile().matches("\\d{10}")) {
                throw new ValidationException("Mobile number must be 10 digits");
            }

            if (vendorDAO.findVendor(vendor.getVendorID()) != null) {
                throw new ValidationException("Vendor already exists");
            }

            if (vendor.getStatus() == null || vendor.getStatus().trim().isEmpty()) {
                vendor.setStatus("ACTIVE");
            }

            return vendorDAO.insertVendor(vendor);

        } catch (ValidationException e) {
            System.out.println("Validation Error: " + e.getMessage());
            return false;
        }
    }

    public java.util.List<Vendor> viewAllVendors() {
        return vendorDAO.viewAllVendors();
    }

    public boolean bookStall(StallBooking booking) {
        try {
            if (booking == null ||
                booking.getStallFee() == null ||
                booking.getStallFee().compareTo(BigDecimal.ZERO) <= 0 ||
                booking.getMarketDate() == null ||
                booking.getStallNo() == null || booking.getStallNo().trim().isEmpty() ||
                booking.getTimeSlot() == null || booking.getTimeSlot().trim().isEmpty()) {

                throw new ValidationException("Invalid booking details");
            }

            StallBooking conflict = bookingDAO.findConflictBooking(
                    booking.getMarketDate(),
                    booking.getStallNo(),
                    booking.getTimeSlot()
            );

            if (conflict != null) {
                throw new BookingConflictException("Already booked");
            }

            booking.setBookingStatus("BOOKED");
            return bookingDAO.insertBooking(booking);

        } catch (ValidationException | BookingConflictException e) {
            System.out.println("Booking Error: " + e.getMessage());
            return false;
        }
    }

    public boolean recordSalesSummary(int bookingID, BigDecimal totalSalesValue, String salesNotes)
            throws ValidationException {

        if (bookingID <= 0 || totalSalesValue == null ||
                totalSalesValue.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValidationException("Invalid sales details");
        }

        return bookingDAO.updateSalesSummary(bookingID, totalSalesValue, salesNotes);
    }

    public java.util.List<StallBooking> listBookingsByVendor(String vendorID) {
        return bookingDAO.findBookingsByVendor(vendorID);
    }

    public java.util.List<StallBooking> listBookingsByMarketDate(java.sql.Date marketDate) {
        return bookingDAO.findBookingsByMarketDate(marketDate);
    }

    public boolean removeVendor(String vendorID, java.sql.Date referenceDate) {
        try {
            if (vendorID == null || vendorID.trim().isEmpty()) {
                throw new ValidationException("VendorID required");
            }

            if (!bookingDAO.findActiveFutureBookingsForVendor(vendorID, referenceDate).isEmpty()) {
                throw new ActiveBookingExistException("Active/Future bookings exist");
            }

            return vendorDAO.deleteVendor(vendorID);

        } catch (ValidationException | ActiveBookingExistException e) {
            System.out.println("Remove Vendor Error: " + e.getMessage());
            return false;
        }
    }

}
