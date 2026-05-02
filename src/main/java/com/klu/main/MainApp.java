package com.klu.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import com.klu.entity.Invoice;
import java.util.List;

public class MainApp {

    public static void main(String[] args) {

        // FORCE Hibernate to detect entity
        Configuration cfg = new Configuration();
        cfg.configure(); // loads hibernate.cfg.xml
        cfg.addAnnotatedClass(Invoice.class); // 🔥 VERY IMPORTANT

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        // Insert data
        Invoice i1 = new Invoice("Rizwana", 5000);
        Invoice i2 = new Invoice("Ali", 3000);

        session.save(i1);
        session.save(i2);

        tx.commit();

        // HQL Query
        List<Invoice> list = session.createQuery("from Invoice", Invoice.class).list();

        for (Invoice i : list) {
            System.out.println(i.getId() + " " + i.getCustomerName() + " " + i.getAmount());
        }

        session.close();
        factory.close();
    }
}