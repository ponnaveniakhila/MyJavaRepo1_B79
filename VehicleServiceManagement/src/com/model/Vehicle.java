package com.model;

public class Vehicle {
	private int  vehicle_id;
	private String vehicle_brand;
	private String vehicle_model;
	private String vehicle_number;
	private String vehicle_type;
	
//	create table vechicle(
//			vechicle_id int,
//			vechicle_brand varchar(50),
//			vehicle_model VARCHAR(50),
//			    vehicle_number VARCHAR(20),
//			    vehicle_type VARCHAR(30),
//			    user_id int,
//			    primary key (vechicle_id)
	public void setVehicle_id(int vehicle_id) {
		this.vehicle_id =vehicle_id;
	}
	public void setVehicle_brand(String vehicle_brand) {
		this.vehicle_brand=vehicle_brand;
	}
	public void setVehicle_modal(String vehicle_modal) {
		this.vehicle_model=vehicle_modal;
	}
	public void setVehicle_number(String vehicle_number) {
		this.vehicle_number=vehicle_number;
	}
	public void setVehicle_type(String vehicle_type) {
		this.vehicle_type=vehicle_type;
	}
	public int getVehicle_id() {
		return vehicle_id;
	}
	public String getVehicle_brand() {
		return vehicle_brand;
	}
	public String getVehicle_modal() {
		return vehicle_model;
	}
	public String getVehicle_number() {
		return vehicle_number;
	}
	public String getVehicle_type() {
		return vehicle_type;
	}

}
