package com.codegnan.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@Data
@Component
public class Person {
	@Value("101")
private int id;
	@Value("Umeshwari")
private String name;
	@Value("umeshwari@gmail.com")
private String email;
	@Autowired
private Address address;
	@Override
	public String toString() {
	return "Person [id=" + id + ", name=" + name + ", email=" + email + ", address=" + address + "]";
	}
	
	
}