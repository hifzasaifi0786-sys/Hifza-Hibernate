package com.learning.configuration;

import org.hibernate.SessionFactory;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.cfgxml.spi.CfgXmlAccessService;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.resource.jdbc.LogicalConnection;

public class HibernateConfiguration {
public static SessionFactory getSessionFactory() {
	// StandardServiceRegistry ssr = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
	
	//Metadata metadata = new MetadataSources(ssr).getMetadataBuilder().build();
	//SessionFactory factory = metadata.buildSessionFactory();

	
	//return factory;
	
	//YA  FIR YE
	

	return new MetadataSources(new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build())

	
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
