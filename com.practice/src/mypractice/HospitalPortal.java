package mypractice;

import java.util.Scanner;

public class HospitalPortal {

	public static void main(String[] args) throws Exception   {
		Scanner sc= new Scanner(System.in);
		System.out.println("Patient id");
		String  id= sc.nextLine();
		System.out.println("enter sickness reson ");
		String reason= sc.nextLine();
		
		System.out.println("Patient emmount");
		int ammount= sc.nextInt();
	
	
		 if (id.trim().isEmpty()) {
	            throw new InvalidPatientIdException("Invalid Patient ID");
	        }

	       
	        if (reason.trim().isEmpty() ||
	            reason.equalsIgnoreCase("null")) {
	            throw new InvalidPatientResonException("Invalid Reason");
	        }
	
	if (ammount==0 || ammount<0) {
		throw  new InvalidPatientammountException("inlvaid emoount1");
		
	}
	System.out.println("Patine id is "+id);
	System.out.println("Patine Reason for is  "+reason);
	System.out.println("Patine need to pay  "+ammount);
	
	}

}
