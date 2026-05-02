package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemoHQL 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Ticket.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        // INSERT
        Transaction tx = session.beginTransaction();

        Ticket t1 = new Ticket("Login Issue", new Date(), "Open", "Error");
        Ticket t2 = new Ticket("Payment Issue", new Date(), "Open", "Failed");

        session.persist(t1);
        session.persist(t2);

        tx.commit();
        System.out.println("Inserted");

        // UPDATE USING HQL
        Transaction tx2 = session.beginTransaction();

        String hql = "update Ticket set name=?1, status=?2 where id=?3";
        Query<?> q = session.createQuery(hql);

        q.setParameter(1, "Updated Issue");
        q.setParameter(2, "Closed");
        q.setParameter(3, 1);

        int result = q.executeUpdate();
        System.out.println("Updated: " + result);

        tx2.commit();

        session.close();
        sf.close();
    }
}