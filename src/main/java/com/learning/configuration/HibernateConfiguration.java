package com.learning.configuration;


import java.util.Properties;

import org.hibernate.SessionFactory;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Environment;

public class HibernateConfiguration {
public static SessionFactory getSessionFactory() {
	
	Properties hibernateProperties = new Properties();
	hibernateProperties.put(Environment.DIALECT,"org.hibernate.dialect.MySQLDialect");
	hibernateProperties.put(Environment.JAKARTA_JDBC_URL,"jdbc:mysql://localhost:3306/ducat");
	hibernateProperties.put(Environment.JAKARTA_JDBC_USER,"root");
	hibernateProperties.put(Environment.JAKARTA_JDBC_PASSWORD,"saifi");
	hibernateProperties.put(Environment.HBM2DDL_AUTO,"update");
	hibernateProperties.put(Environment.SHOW_SQL,"true");
	hibernateProperties.put(Environment.FORMAT_SQL,"true");
	
	
	
	

	


	return new MetadataSources(new StandardServiceRegistryBuilder().applySettings(hibernateProperties).build()).addAnnotatedClass(com.learning.entity.Employee.class).addAnnotatedClass(com.learning.entity.Address.class)


	.getMetadataBuilder().build().buildSessionFactory();
	
	
}}
