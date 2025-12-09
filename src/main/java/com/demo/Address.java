package com.demo;

import org.springframework.stereotype.Component;

@Component
public class Address {
	
	private int princode;
	private String city;
	public int getPrincode() {
		return princode;
	}
	public void setPrincode(int princode) {
		this.princode = princode;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
//	@Override
//	public String toString() {
//		return "Address [princode=" + princode + ", city=" + city + "]";
//	}
	
	

}
