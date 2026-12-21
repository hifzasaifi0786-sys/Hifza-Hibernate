package com.learning.main;


import org.hibernate.cfg.Configuration;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.MutationQuery;
import org.hibernate .query.Query;

import com.learning.configuration.HibernateConfiguration;
import com.learning.entity.Employee;
import org.hibernate.Session;
//import org.hibernate.SessionFactory;
import org.hibernate.Transaction;


import com.learning.configuration.HibernateConfiguration;
import com.learning.entity.Employee;
//import com.mysql.cj.Query;




public class main {


public static void main(String[] args) {

Employee e = new Employee();	

//Configuration cfg = new Configuration().configure("hibernate.cfg.xml");

SessionFactory sessionFactory = HibernateConfiguration.getSessionFactory();//ye hai session factory ka obj
	Session session = sessionFactory.openSession();

	Transaction transaction =  session.beginTransaction();
	
	
session.persist(e);
transaction.commit();
	
	
	
	//maximum name k liye 
	Query query = session.createQuery("select max(name) from hclEmp");
	List list  = query.getResultList();
System.out.println(list);
sessionFactory.close();






}
	
}
