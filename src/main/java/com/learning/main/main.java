package com.learning.main;
import java.util.ArrayList;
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

Employee employee1 = new Employee("Kamla","Male",90000);	

Address address1 = new Address( "Meerut", "UP");
Address address2 = new Address("GZB", "UP");
Address address3 = new Address("Gurgaon", "UP");
Address address4 = new Address("Noida", "UP");
//add a list obj
List<Address>listOfAddresses = new ArrayList();
listOfAddresses.add(address1);
listOfAddresses.add(address2);
listOfAddresses.add(address3);
listOfAddresses.add(address4);



employee1.setAddress(listOfAddresses);


SessionFactory sessionFactory = HibernateConfiguration.getSessionFactory();//ye hai session factory ka obj
	Session session = sessionFactory.openSession();

	Transaction transaction =  session.beginTransaction();
	
	session.persist(employee1);
	session.persist(address1);
	session.persist(address2);
	session.persist(address3);
	session.persist(address4);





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
