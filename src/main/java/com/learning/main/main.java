package com.learning.main;


//import org.hibernate.cfg.Configuration;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.MutationQuery;
import org.hibernate .query.Query;

import com.learning.configuration.HibernateConfiguration;
import com.learning.entity.Employee;
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
import org.hibernate.Transaction;


//import com.learning.configuration.HibernateConfiguration;
//import com.learning.entity.Employee;
//import com.mysql.cj.Query;




public class main {


public static void main(String[] args) {

Employee e = new Employee();	

//Configuration cfg = new Configuration().configure("hibernate.cfg.xml");

SessionFactory sessionFactory = HibernateConfiguration.getSessionFactory();//ye hai session factory ka obj
	Session session = sessionFactory.openSession();

	Transaction transaction =  session.beginTransaction();
	
	//ye heavy weighted hai
//sesion.persist(e);
//transaction.commit();

	//ye hmm get se fetch krenge//
	
	
	//Employee employee = session.get(Employee.class, 1);
//get ki jagah find bhi use kr skte hai 
	//Employee employee = session.find(Employee.class, 3);
//System.out.println(employee);
	
	
	//get ki jagah ek or bhi method use kr skte hai jiska naam h load 

//session.load(e, 4);
	

//System.out.println(e);

//Query query = session.createQuery("from hclEmp",Employee.class);
	//List list  = query.list();
//list ye sari list nikalne k liye hai 
	//ek or hai getResultList(); ye bhi whi de raha hai 

//System.out.println(list);
	
//ab pagination ka krega 

//query.setFirstResult(3);
//query.setMaxResults(5);
//List list = 	query.list();
//isne read krna 3 k baad kiya hai 
//System.out.println(list);

//ab mutation krenge 

//MutationQuery mutationQuery = session.createMutationQuery("update hclEmp set name = :n where id = :i ");

//mutationQuery.setParameter("n","PARDHAN");
//mutationQuery.setParameter("i", 6);	
//mutationQuery.executeUpdate();
//transaction.commit();
//transaction.commit();at the kuch changeas chahte hai data base promne m toh isse lanna pdega


//ab delete k liye 
//MutationQuery mutationQuery = session.createMutationQuery("delete from hclEmp where id = :i ");

//mutationQuery.setParameter("i", 10);	
//mutationQuery.executeUpdate();
//transaction.commit();

	
	
	//maximum name k liye 
	Query query = session.createQuery("select max(name) from hclEmp");
	List list  = query.getResultList();
System.out.println(list);
sessionFactory.close();






}
	
}
