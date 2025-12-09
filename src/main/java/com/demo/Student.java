package com.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {
	
	private int id;
	
	private String name;
	
	
	private Address address;
	
	public Student() {
		System.out.println("Object is created...");
	}
	
	@Autowired
	public Student(Address address) {
		
		System.out.println("const called...");
		this.address = address;
		
		System.out.println(address.toString());
	}
	
	public Address getAddress() {
		return address;
	}
	
	@Autowired
	public void setAddress(Address address) {
		System.out.println("setter called");
		
		this.address = address;
		System.out.println(address.toString());
	}

	

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", address=" + address + "]";
	}

	
	
	

}
