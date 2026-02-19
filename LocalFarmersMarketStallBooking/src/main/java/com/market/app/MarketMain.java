package com.market.app;

import java.util.Scanner;
import java.sql.Date;
import java.math.BigDecimal;
import java.util.List;

import com.market.bean.Vendor;
import com.market.bean.StallBooking;
import com.market.service.MarketService;
import com.market.util.ValidationException;
import com.market.util.BookingConflictException;
import com.market.util.ActiveBookingExistException;

public class MarketMain {

    public static void main(String[] args) {

        MarketService service = new MarketService();
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        System.out.println("=== Local Farmers' Market Stall Booking System ===");

        do {
            System.out.println("\n1. Register Vendor");
            System.out.println("2. View All Vendors");
            System.out.println("3. Book Stall");
            System.out.println("4. Record Sales Summary");
            System.out.println("5. List Bookings by Vendor");
            System.out.println("6. List Bookings by Market Date");
            System.out.println("7. Remove Vendor");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            choice = Integer.parseInt(sc.nextLine());

            try {
                switch (choice) {

                case 1:
                    Vendor v = new Vendor();

                    System.out.print("Vendor ID: ");
                    v.setVendorID(sc.nextLine());

                    System.out.print("Vendor Name: ");
                    v.setVendorName(sc.nextLine());

                    System.out.print("Farm / Shop Name: ");
                    v.setFarmOrShopName(sc.nextLine());

                    System.out.print("Product Category: ");
                    v.setProductCategory(sc.nextLine());

                    System.out.print("Mobile: ");
                    v.setMobile(sc.nextLine());

                    System.out.print("Email: ");
                    v.setEmail(sc.nextLine());

                    System.out.print("City / Village: ");
                    v.setCityOrVillage(sc.nextLine());

                    v.setStatus("ACTIVE");

                    service.registerNewVendor(v);
                    System.out.println("Vendor Registered Successfully");
                    break;

                case 2:
                    List<Vendor> vendors = service.viewAllVendors();
                    vendors.forEach(ven ->
                        System.out.println(ven.getVendorID() + " | " + ven.getVendorName())
                    );
                    break;

                case 3:
                    StallBooking booking = new StallBooking();

                    System.out.print("Vendor ID: ");
                    booking.setVendorID(sc.nextLine());

                    System.out.print("Market Date (yyyy-mm-dd): ");
                    booking.setMarketDate(Date.valueOf(sc.nextLine()));

                    System.out.print("Stall No: ");
                    booking.setStallNo(sc.nextLine());

                    System.out.print("Zone: ");
                    booking.setZone(sc.nextLine());

                    System.out.print("Time Slot: ");
                    booking.setTimeSlot(sc.nextLine());

                    System.out.print("Booking Date (yyyy-mm-dd): ");
                    booking.setBookingDate(Date.valueOf(sc.nextLine()));

                    System.out.print("Stall Fee: ");
                    booking.setStallFee(sc.nextBigDecimal());
                    sc.nextLine();

                    System.out.print("Payment Status: ");
                    booking.setPaymentStatus(sc.nextLine());

                    service.bookStall(booking);
                    System.out.println("Stall Booked Successfully");
                    break;

                case 4:
                    System.out.print("Booking ID: ");
                    int bookingID = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Total Sales Value: ");
                    BigDecimal sales = sc.nextBigDecimal();
                    sc.nextLine();

                    System.out.print("Sales Notes: ");
                    String notes = sc.nextLine();

                    service.recordSalesSummary(bookingID, sales, notes);
                    System.out.println("Sales Summary Updated");
                    break;

                case 5:
                    System.out.print("Vendor ID: ");
                    String vid = sc.nextLine();

                    service.listBookingsByVendor(vid)
                           .forEach(b ->
                                System.out.println(b.getBookingID() + " | " +
                                                   b.getMarketDate() + " | " +
                                                   b.getStallNo() + " | " +
                                                   b.getBookingStatus())
                           );
                    break;

                case 6:
                    System.out.print("Market Date (yyyy-mm-dd): ");
                    Date d = Date.valueOf(sc.nextLine());

                    service.listBookingsByMarketDate(d)
                           .forEach(b ->
                                System.out.println(b.getStallNo() + " | " +
                                                   b.getVendorID() + " | " +
                                                   b.getBookingStatus())
                           );
                    break;

                case 7:
                    System.out.print("Vendor ID: ");
                    String delID = sc.nextLine();

                    service.removeVendor(delID, new Date(System.currentTimeMillis()));
                    System.out.println("Vendor Removed Successfully");
                    break;

                case 8:
                    System.out.println("Exited");
                    break;

                default:
                    System.out.println("Invalid Choice");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 8);

        sc.close();
    }
}
