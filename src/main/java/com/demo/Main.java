package com.demo;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.FileSystemXmlApplicationContext;

//@ComponentScan(basePackages = "com.demo")
public class Main {
	
	public static void main(String[] args) {
		System.out.println("before BeanFactory....");
		//BeanFactory bf = new FileSystemXmlApplicationContext("C:\\Users\\mores\\eclipse-workspace\\SpringDemo\\src\\main\\java\\com\\demo\\bean.xml");
		
		 AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Main.class); 
		
		System.out.println("after BeanFactory....");
		
		context.scan("com.demo");
		
		Student st = context.getBean(Student.class);
		
		
		
		st.setId(101);
		st.setName("abc");
		st.getAddress().setCity("Pune");
		st.getAddress().setPrincode(62);
//		
		System.out.println(st);
		
		context.close();
		
	}

}
