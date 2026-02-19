package com.market.dao;

import java.sql.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.market.bean.StallBooking;
import com.market.util.HibernateUtil;

public class StallBookingDAO {

    public boolean insertBooking(StallBooking booking) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();
            session.persist(booking);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.out.println(e.getMessage());
            return false;
        } finally {
            session.close();
        }
    }

    public StallBooking findBooking(int bookingID) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        StallBooking b = session.get(StallBooking.class, bookingID);
        session.close();
        return b;
    }

    public List<StallBooking> findBookingsByVendor(String vendorID) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<StallBooking> q = session.createQuery(
                "FROM StallBooking s WHERE s.vendorID = :vid",
                StallBooking.class);
        q.setParameter("vid", vendorID);
        List<StallBooking> list = q.list();
        session.close();
        return list;
    }

    public List<StallBooking> findBookingsByMarketDate(Date marketDate) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<StallBooking> q = session.createQuery(
                "FROM StallBooking s WHERE s.marketDate = :md",
                StallBooking.class);
        q.setParameter("md", marketDate);
        List<StallBooking> list = q.list();
        session.close();
        return list;
    }

    public StallBooking findConflictBooking(Date marketDate, String stallNo, String timeSlot) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<StallBooking> q = session.createQuery(
                "FROM StallBooking s WHERE s.marketDate = :md AND s.stallNo = :sn AND s.timeSlot = :ts AND s.bookingStatus = 'BOOKED'",
                StallBooking.class);
        q.setParameter("md", marketDate);
        q.setParameter("sn", stallNo);
        q.setParameter("ts", timeSlot);

        List<StallBooking> list = q.list();
        session.close();
        return list.isEmpty() ? null : list.get(0);
    }

    public boolean updateSalesSummary(int bookingID, java.math.BigDecimal totalSalesValue, String salesNotes) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();
            StallBooking booking = session.get(StallBooking.class, bookingID);
            if (booking == null) return false;

            booking.setTotalSalesValue(totalSalesValue);
            booking.setSalesNotes(salesNotes);
            booking.setBookingStatus("COMPLETED");

            session.merge(booking);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.out.println(e.getMessage());
            return false;
        } finally {
            session.close();
        }
    }

    public List<StallBooking> findActiveFutureBookingsForVendor(String vendorID, Date referenceDate) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<StallBooking> q = session.createQuery(
                "FROM StallBooking s WHERE s.vendorID = :vid AND s.bookingStatus = 'BOOKED' AND s.marketDate >= :ref",
                StallBooking.class);

        q.setParameter("vid", vendorID);
        q.setParameter("ref", referenceDate);

        List<StallBooking> list = q.list();
        session.close();
        return list;
    }
}
