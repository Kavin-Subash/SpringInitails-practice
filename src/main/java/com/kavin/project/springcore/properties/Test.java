package com.kavin.project.springcore.properties;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext ctx=new ClassPathXmlApplicationContext("com/kavin/project/springcore/properties/config.xml");
		CountriesAndLanguages bean=(CountriesAndLanguages) ctx.getBean("countiresAndLangs");
		System.out.println(bean);
		
	}

}
