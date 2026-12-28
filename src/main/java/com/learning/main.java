package com.learning;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.learning.entity.Employee;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
ApplicationContext ioc=new ClassPathXmlApplicationContext("application-context.xml");
Employee bean=ioc.getBean("emp", Employee.class);
System.out.println(bean);
	
Employee bean2=ioc.getBean("emp2", Employee.class);
System.out.println(bean2);
	
	}

}
