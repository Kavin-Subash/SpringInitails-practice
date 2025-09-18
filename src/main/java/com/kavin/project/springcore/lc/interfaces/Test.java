package com.kavin.project.springcore.lc.interfaces;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;

public class Test {

	public static void main(String[] args) {
		AbstractApplicationContext ctx=new ClassPathXmlApplicationContext("com/kavin/project/springcore/lc/interfaces/config.xml");
		Patient bean=(Patient) ctx.getBean("patient");
		System.out.println(bean);
		ctx.registerShutdownHook();
	}

}
