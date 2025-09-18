package com.kavin.project.springcore;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext ctx=new ClassPathXmlApplicationContext("config.xml");
		Employee bean = (Employee)ctx.getBean("emp");
		System.out.println("Employee Id: "+bean.getId());
		System.out.println("Employee Name: "+bean.getName());
		
	}

}
