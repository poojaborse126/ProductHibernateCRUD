package com.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class InsertData {
public static void main(String[] args) {
	
	Configuration cfg = new Configuration().configure();
	SessionFactory sf = cfg.buildSessionFactory();
	Session session = sf.openSession();
	Transaction transaction = session.beginTransaction();

	Product p = new Product("Pen",50,50,"Accessories");
	session.save(p);  
	transaction.commit();
	
	System.out.println("Data added Successfully...");
	
}
}
