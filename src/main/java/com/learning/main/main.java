package com.learning.main;


import org.hibernate.cfg.Configuration;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.learning.entity.Employee;




public class main {


public static void main(String[] args) {

Employee e = new Employee("Ansh", "Male",60000);	

Configuration cfg = new Configuration().configure("hibernate.cfg.xml");

SessionFactory sessionFactory = cfg.buildSessionFactory();//ye hai session factory ka obj
	Session session = sessionFactory.openSession();

	Transaction transaction = session.beginTransaction();
	
	
session.persist(e);
transaction.commit();

}	
	
}
