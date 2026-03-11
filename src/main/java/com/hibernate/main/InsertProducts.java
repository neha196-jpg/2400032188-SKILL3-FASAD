package com.hibernate.main;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernate.entity.Product;
import com.hibernate.util.HibernateUtil;

public class InsertProducts {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(new Product("Laptop","Electronics",50000,10));
        session.save(new Product("Mobile","Electronics",20000,5));
        session.save(new Product("Tablet","Electronics",15000,7));
        session.save(new Product("Headphones","Accessories",2000,20));
        session.save(new Product("Keyboard","Accessories",1500,15));
        session.save(new Product("Mouse","Accessories",800,30));

        tx.commit();
        session.close();

        System.out.println("Products inserted successfully");
    }
}