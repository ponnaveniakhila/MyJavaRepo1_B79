package com.vcube.empportal.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

//remove the comments in pom.xml
//this class is  
//pojo:
//DTO
//data model

@Entity // this is used to create a table in data base
@Table(name = "employee79")
@Getter
@Setter
public class Employee { // this is encapsulate class. uI lo vunna data data base to stroe cheyyali anna
						// , data base data reprent cheyyali anna we need a class.

	@Id // this create a primary key
	@GeneratedValue(strategy = GenerationType.IDENTITY) // it is used to autometically generate primary key value
	Integer eid;
	String ename;
	Double salary;
	Integer age;
	String city;
	String state;

}
