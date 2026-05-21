package com.client;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.model.Student;

public class Test {
	public static void main(String[] args) {
		ApplicationContext apc = new ClassPathXmlApplicationContext("bean.xml");
		Student s =(Student)apc.getBean("st");
		System.out.println(s.getId());
		System.out.println(s.getName());
		System.out.println(s.getAddress().getCity());
		System.out.println(s.getAddress().getState());
	}

}
