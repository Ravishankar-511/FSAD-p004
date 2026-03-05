package model;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class BookManager {
	
	private static final Object E ;

	public String insertBook(Book B)throws Exception{
		SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		Session session = factory.openSession();
		session.getTransaction().begin();
		session.persist(E); //INSERT OPERATION
		session.getTransaction().commit();
		session.close();
		factory.close();
		return "New book has been added";
	}
}
