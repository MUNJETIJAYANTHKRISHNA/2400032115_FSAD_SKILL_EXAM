package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {
    public static void main(String[] args) {
        // Build SessionFactory from hibernate.cfg.xml
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory sessionFactory = cfg.buildSessionFactory();

        // Insert a Payment record
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            Payment p = new Payment();
            p.setId(1);
            p.setName("Jayanth");
            p.setDate("09-03-2026");
            p.setStatus("Success");
            session.save(p);
            session.getTransaction().commit();
            System.out.println("Inserted Payment record.");
        }

        // Delete the Payment record using HQL named parameter
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            Query<?> q = session.createQuery("delete from Payment where id = :pid");
            q.setParameter("pid", 1);
            int deleted = q.executeUpdate();
            session.getTransaction().commit();
            System.out.println("Deleted records count: " + deleted);
        }

        sessionFactory.close();
    }
}
