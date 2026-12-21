package com.learning.configuration;

import java.util.Properties;

import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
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
	
	
	
	
	
	// StandardServiceRegistry ssr = new StandardServiceRegistryBuilder().applySettings(hibernateProperties).build();
	
	//Metadata metadata = new MetadataSources(ssr).addAnnotatedClass(com.learning.entity.Employee.class).getMetadataBuilder().build();
	//SessionFactory factory = metadata.buildSessionFactory();

	
	//return factory;
	
	//YA  FIR YE
	

	return new MetadataSources(new StandardServiceRegistryBuilder().applySettings(hibernateProperties).build()).addAnnotatedClass(com.learning.entity.Employee.class)

	
	.getMetadataBuilder().build().buildSessionFactory();
	
	//java mapping file ha usse hm annotation based usse hm java m achange kr skte hai 
	//always annotation based he rhega iskaa logic 
	//ussse kahenge jisme hm annotation laga le
	//annotatin based ka entity package m employee class m
	//is class m annotation lgegi 
	
	
	//bt jo cofiguration file hai usse hm java based m change krte h java based uuse kahenge
	//.java based h
//cfg ka logic yhi likha jyega iise claas m

}}
