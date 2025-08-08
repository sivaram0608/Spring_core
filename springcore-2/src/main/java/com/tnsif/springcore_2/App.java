package com.tnsif.springcore_2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
  public static void main(String[] args) {
	  {//loads the config file
		  ApplicationContext context =new ClassPathXmlApplicationContext("spring-config.xml");
		
		  
		  College college =context.getBean("college",College.class);
		  college.showCollegeDetails();
	  }
  }
}
