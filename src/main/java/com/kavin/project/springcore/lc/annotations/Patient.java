package com.kavin.project.springcore.lc.annotations;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

public class Patient{
	
	private int id;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	@PostConstruct
	public void init() {
		System.out.println("Initialized");
	}
	
	@PreDestroy
	public void delete() {
		System.out.println("Destroyed");
	}

	@Override
	public String toString() {
		return "Patient [id=" + id + "]";
	}

	
}
