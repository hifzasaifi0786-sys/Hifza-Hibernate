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

address1.setEmployee(employee1);
address2.setEmployee(employee1);
address3.setEmployee(employee1);
address4.setEmployee(employee1);




//add a list obj
List<Address>listOfAddresses = List.of(address1,address2,address3,address4);


employee1.setAddress(listOfAddresses);


SessionFactory sessionFactory = HibernateConfiguration.getSessionFactory();//ye hai session factory ka obj
	Session session = sessionFactory.openSession();

	Transaction transaction =  session.beginTransaction();
	
//	session.persist(employee1);
//	session.persist(address1);
//	session.persist(address2);
//	session.persist(address3);
//	session.persist(address4);
	//AGE ADDRESS SE EMPLOYEE NIKALNA HO TOH BY DORECTIONAL KRNA PDTA HAI EXTREA COLUMN ADD KRNA HOTA H


//session.persist(address1);
//transaction.commit();
	//employee se address kaise nikale
	
//Employee employee = session.find(Employee.class, 1);
//	System.out.println(employee);
//	System.out.println(employee.getAddress());
//	
	
	//isse getadd ko call krenge
	//outputfrom
    //Employee_Address a1_0 
//join
   // Address a1_1 
        //on a1_1.id=a1_0.address_id 
//where
    //a1_0.Employee_id=?
//Employee [id=1, name=Kamla, gender=Male, salary=90000, address=[Address [id=1, city=Meerut, state=UP], Address [id=2, city=GZB, state=UP], Address [id=3, city=Gurgaon, state=UP], Address [id=4, city=Noida, state=UP]]]
//[Address [id=1, city=Meerut, state=UP], Address [id=2, city=GZB, state=UP], Address [id=3, city=Gurgaon, state=UP], Address [id=4, city=Noida, state=UP]]
//
	
	
	//address se employee nikalna ho toh 
	session.persist(employee1);
	
	transaction.commit();
	
	
	Address add1 = session.find(Address.class,address1.getId());
	Address add2 = session.find(Address.class,address2.getId());
	Address add3 = session.find(Address.class,address3.getId());
	Address add4 = session.find(Address.class,address4.getId());
	
	System.out.println(add1);
	System.out.println(add1.getEmployee());
	
	System.out.println(add2);
	System.out.println(add2.getEmployee());
	
	System.out.println(add3);
System.out.println(add3.getEmployee());
	
	System.out.println(add4);
	System.out.println(add4.getEmployee());
//	
	
	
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
