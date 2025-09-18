package com.kavin.project.springcore.reference;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext ctx=new ClassPathXmlApplicationContext("com/kavin/project/springcore/reference/config.xml");
		Student bean=(Student) ctx.getBean("student");
		System.out.println(bean);
		
	}

}
