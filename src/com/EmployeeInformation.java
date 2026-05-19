package com;

//file Employee.Java
 class Employee {
	String name,ssn,dept;
	int salary;
	public Employee(String name,String ssn,String dept,int salary) {
		this.name = name;
		this.ssn = ssn;
		this.dept = dept;
		this.salary = salary;
	}
}
//file EmployeeImplementation.java
 class EmployeeImplementation {
	public Employee getEmployeeInfo(String str) {
		String name = "";
		String ssn = "";
		String dept = "";
		int salary = 0;
		String[] employeeInfo = str.split("@|-|#");
		name = employeeInfo[0];
		ssn = employeeInfo[1];
		dept = employeeInfo[2];
		salary = Integer.parseInt(employeeInfo[3]);
		Employee emp = new Employee(name, ssn, dept, salary);
		return emp;
	}
	public String getEmployeeDept(Employee e) {
		String dept = "";
		String SSN = e.ssn.substring(e.ssn.length() - 3);
		int ssnNumber = Integer.parseInt(SSN);
		if(ssnNumber >= 1 && ssnNumber <= 60 ) {
			dept = "L1";
		} else if(ssnNumber >= 061 && ssnNumber <= 120 ) {
			dept = "L2";
		} else if(ssnNumber >= 121 && ssnNumber <= 180 ) {
			dept = "L3";
		} else {
			
		}
		dept = "L4";
		return dept;
	}
}
//file EmployeeInformation.java
public class EmployeeInformation {
	public static void main(String[] args) {
		String empInfo = "Amit Rai@1PC16CS061-ALU#8";
		EmployeeImplementation empImp = new EmployeeImplementation();
		Employee emp = empImp.getEmployeeInfo(empInfo);
		String dept = empImp.getEmployeeDept(emp);
		System.out.println("Emp Name: "+emp.name);
		System.out.println("Emp SSN: "+emp.ssn);
		System.out.println("Emp Dept Name: "+emp.dept);
		System.out.println("Emp Salary: "+emp.salary+"LPA");
		System.out.println("Emp Dept: "+dept);
	}
}