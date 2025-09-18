package com.kavin.project.springcore.list;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext ctx=new ClassPathXmlApplicationContext("com/kavin/project/springcore/list/configHospital.xml");
		Hospital bean=(Hospital) ctx.getBean("hospital");
		System.out.println(bean.getName());
		System.out.println(bean.getDepartments());
		System.out.println(bean.getDepartments().getClass());
	}

}
