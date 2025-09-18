package com.kavin.project.springcore.innerbeans;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.CommonAnnotationBeanPostProcessor;


public class Test {

	public static void main(String[] args) {
		ApplicationContext ctx=new ClassPathXmlApplicationContext("com/kavin/project/springcore/innerbeans/config.xml");
		Employee bean=(Employee) ctx.getBean("employee");
		Employee bean1=(Employee) ctx.getBean("employee");
		System.out.println(bean.hashCode());
		System.out.println(bean1.hashCode());
	}

}
