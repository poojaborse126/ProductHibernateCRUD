package com.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ProductCrudOperations {

	static Configuration cfg = new Configuration().configure();
	static SessionFactory sf = cfg.buildSessionFactory();

	public static void insertProduct() {

		Session session = sf.openSession();
		Transaction transaction  = session.beginTransaction();

		Product p = new Product("Keyboard", 1200, 8, "Accessories");
		session.save(p);
		transaction.commit();

		System.out.println("Data added Successfully...");
		session.close();
	}

	public static void updateProduct() {

		Session session = sf.openSession();
		Transaction transaction = session.beginTransaction();

		Product p = session.get(Product.class, 1);

		System.out.println("Details...");
		System.out.println(p);

		if (p != null) {
			p.setPname("Chair");
			p.setPrice(4500);
			p.setCategory("Furniture");
			p.setQuantity(15);

			transaction.commit();

			System.out.println("Data Updated Successfully...");
		} else {
			transaction.rollback();
			System.out.println("Product Not Found...");
		}
		session.close();
	}

	public static void deleteProduct() {

		Session session = sf.openSession();
		Transaction transaction = session.beginTransaction();

		Product p = session.get(Product.class, 1);

		if (p != null) {
		    session.delete(p);
		    transaction.commit();

		    System.out.println("Data Deleted Successfully...");
		} else {
		    transaction.rollback();
		    System.out.println("Product Not Found...");
		}

		session.close();
	}

	public static void selectProduct() {

		Session session = sf.openSession();

		Product p = session.get(Product.class, 1);

		System.out.println("Details...");
		System.out.println(p);
		session.close();
	}

	public static void main(String[] args) {
		ProductCrudOperations pco = new ProductCrudOperations();
		pco.insertProduct();
		pco.selectProduct();
		pco.updateProduct();
		pco.deleteProduct();
		sf.close();
	}

}
