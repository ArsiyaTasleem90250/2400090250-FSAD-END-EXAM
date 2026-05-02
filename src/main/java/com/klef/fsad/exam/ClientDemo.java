package com.klef.fsad.exam;

import java.util.Date;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory factory = new Configuration().configure().buildSessionFactory();

        // INSERT OPERATION
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        CustomerAccount ca = new CustomerAccount();
        ca.setName("Arshhsyri");
        ca.setDescription("Premium Customer");
        ca.setDate(new Date());
        ca.setStatus("Active");

        session.persist(ca);

        tx.commit();
        session.close();

        System.out.println("Record Inserted Successfully");

        
        Session session2 = factory.openSession();
        Transaction tx2 = session2.beginTransaction();

        int updateId = 1; 

        CustomerAccount existing = session2.get(CustomerAccount.class, updateId);

        if(existing != null)
        {
            existing.setName("Tasleem");
            existing.setStatus("Inactive");

            session2.merge(existing);
            System.out.println("Record Updated Successfully");
        }
        else
        {
            System.out.println("Record Not Found");
        }

        tx2.commit();
        session2.close();

        factory.close();
    }
}