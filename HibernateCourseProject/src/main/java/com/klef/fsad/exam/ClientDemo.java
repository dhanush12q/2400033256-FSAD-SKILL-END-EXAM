package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Course c = new Course();
        c.setName("Hibernate");
        c.setDescription("ORM Framework");
        c.setDate(new Date());
        c.setStatus("Active");

        session.save(c);

        tx.commit();
        session.close();

        System.out.println("Inserted ID: " + c.getId());

        Session session2 = HibernateUtil.getSessionFactory().openSession();

        Course fetched = session2.get(Course.class, c.getId());

        if(fetched != null) {
            System.out.println("ID: " + fetched.getId());
            System.out.println("Name: " + fetched.getName());
            System.out.println("Description: " + fetched.getDescription());
            System.out.println("Date: " + fetched.getDate());
            System.out.println("Status: " + fetched.getStatus());
        } else {
            System.out.println("Not Found");
        }

        session2.close();
    }
}
