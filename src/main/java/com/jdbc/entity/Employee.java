package com.jdbc.entity;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Getter
public class Employee {
	private int id;
	private String name;
	private float salary;
	private String dept;
	private String deg;
		
}
