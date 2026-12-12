package com.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UpdateData {
	public static void main(String[] args) {
		Configuration cfg = new Configuration().configure();
		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();
		Transaction transaction = session.beginTransaction();
		Product p = session.get(Product.class, 2);
		
		System.out.println("Details...");
		System.out.println(p);
		
		p.setPname("Mobile");
		p.setPrice(26000);
		p.setCategory("Electronics");
		p.setQuantity(6);
		session.saveOrUpdate(p); 
		transaction.commit();
		System.out.println("Data Updated Successfully...");
		
	}
}
