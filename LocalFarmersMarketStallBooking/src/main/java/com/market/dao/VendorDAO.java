package com.market.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.market.bean.Vendor;
import com.market.util.HibernateUtil;

public class VendorDAO {

    public Vendor findVendor(String vendorID) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Vendor v = session.get(Vendor.class, vendorID);
        session.close();
        return v;
    }

    public List<Vendor> viewAllVendors() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Vendor> q = session.createQuery("FROM Vendor", Vendor.class);
        List<Vendor> list = q.list();
        session.close();
        return list;
    }

    public boolean insertVendor(Vendor vendor) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();
            session.persist(vendor);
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

    public boolean updateVendorStatus(String vendorID, String status) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();
            Vendor vendor = session.get(Vendor.class, vendorID);
            if (vendor == null) return false;

            vendor.setStatus(status);
            session.merge(vendor);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            return false;
        } finally {
            session.close();
        }
    }

    public boolean deleteVendor(String vendorID) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();
            Vendor vendor = session.get(Vendor.class, vendorID);
            if (vendor == null) return false;

            session.remove(vendor);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            return false;
        } finally {
            session.close();
        }
    }
}
