package com.controller;

import java.util.Scanner;

import com.daoimp.Repo;
import com.model.Vehicle;

public class MainClass {

	public static void main(String[] args) {

		Repo repo = new Repo();
		Vehicle v = new Vehicle();

		Scanner sc = new Scanner(System.in);
		System.out.println("1: Retive()");
		System.out.println("2: insert()");
		System.out.println("3: updateById()");
		System.out.println("4: delete()");
		int number = sc.nextInt();
		switch (number) {
		case 1:
			repo.Retrive();
			break;
		case 2:

			System.out.println("enter the id");
			int id = sc.nextInt();
			System.out.println("enter the brand");
			String brand = sc.next();
			System.out.println("enter the modal");
			String modal = sc.next();
			System.out.println("enter the number");
			String vnumber = sc.next();
			System.out.println("enter the type");
			String type = sc.next();
			v.setVehicle_id(id);
			v.setVehicle_brand(brand);
			v.setVehicle_modal(modal);
			v.setVehicle_number(vnumber);
			v.setVehicle_type(type);
			repo.insert(v);

			break;
		case 3:
			System.out.println("enter the id");
			int id1 = sc.nextInt();
			System.out.println("enter the brand");
			String brand1 = sc.next();
			System.out.println("enter the modal");
			String modal1 = sc.next();
			System.out.println("enter the number");
			String vnumber1 = sc.next();
			System.out.println("enter the type");
			String type1 = sc.next();
			v.setVehicle_id(id1);
			v.setVehicle_brand(brand1);
			v.setVehicle_modal(modal1);
			v.setVehicle_number(vnumber1);
			v.setVehicle_type(type1);
			repo.updateById(id1, v);
			break;
		case 4:
			System.out.println("enter the id");
			int id2 = sc.nextInt();
			repo.delete(id2);
			break;
		default:
			System.out.println("sommething issue");

		}

	}

}
