package mypractice;

public class VehicleCar {

	public static void main(String[] args) {
		Vehicle2 v= new Car2();
		//variable access depends on the reference
		//type. So, if you do Vehicle v equals new Car, then v speed will use the vehicle value, which is 50
		System.out.println(v.speed);
		v.display();

	}

}
