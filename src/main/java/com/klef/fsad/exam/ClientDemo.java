package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Supplier.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Supplier s = new Supplier("ABC Suppliers", "Electronics", new Date(), "Active");
        session.save(s);

        tx.commit();
        System.out.println("Inserted");

        Transaction tx2 = session.beginTransaction();

        Supplier sup = session.get(Supplier.class, 1);
        if(sup != null)
        {
            sup.setName("XYZ Suppliers");
            sup.setStatus("Inactive");
            session.update(sup);
        }

        tx2.commit();
        System.out.println("Updated");

        session.close();
        sf.close();
    }
}