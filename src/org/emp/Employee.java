package org.emp;

import javax.swing.Spring;

public class Employee {
	
	private void empId() {
		System.out.println("EMPLOYEE DETAILS");

	}
private void empId(long phNum,String name,String emailId,float weight,char gender) {
System.out.println("phNum:"+phNum);
System.out.println("name:"+name);
System.out.println("emilid:"+emailId);
System.out.println("weight:"+weight);
System.out.println("gender:"+gender);

}
public static void main(String[] args) {
	Employee e=new Employee();
	e.empId();
	e.empId(675445676, "ajay", "ajay453@gmail.com", 78.999f, 'm');
}
}
