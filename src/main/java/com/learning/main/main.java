package com.learning.main;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.learning.configuration.HibernateConfiguration;
import com.learning.entity.Address;
import com.learning.entity.Employee;





public class main {


public static void main(String[] args) {

Employee employee1 = new Employee("Vimal","Male",90000);	
employee1.setId(1);

Address address1 = new Address( "Meerut", "UP");
//address1.setEmployee(employee1);
employee1.setAddress(address1);
SessionFactory sessionFactory = HibernateConfiguration.getSessionFactory();//ye hai session factory ka obj
	Session session = sessionFactory.openSession();

	Transaction transaction =  session.beginTransaction();
	
	
session.persist(employee1);
//session.persist(address1);
transaction.commit();
	
	
	
	//find
//Employee employee =	session.find(Employee.class, 1);
//System.out.println(employee);
	//System.out.println(employee.getAddress());

//address k obj k liye

	//Address address = session.find(Address.class, 1);
//System.out.println(address);

//address employee aya h ya nhi to address se get employee call krle
//System.out.println(address.getEmployee());
//sessionFactory.close();





}
	
}
