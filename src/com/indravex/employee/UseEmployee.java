package com.indravex.employee;

import java.util.Iterator;
import java.util.List;
import java.util.Scanner;
import java.util.Vector;

public class UseEmployee {
	public static void main(String[] args) {
		List<Employee> empList = new Vector<>();
		Scanner sc = new Scanner(System.in);

		while(true) {
			System.out.println("=====Employee Management======");
			System.out.println("1. Add employee records");
			System.out.println("2. Search employee by ID");
			System.out.println("3. Remove employee by ID");
			System.out.println("4. Display all employees");
			System.out.println("5. Count total employees");
			System.out.println("6. Exit");

			System.out.println("Enter choice:");
			int choice = sc.nextInt();
			sc.nextLine();

			switch(choice) {


			case 1:
			System.out.println("Enter Number of Employees: ");
			int n = sc.nextInt();

			for(int i=0;i<n;i++) {
				System.out.println("Enter Employee "+(i+1)+". details");
				System.out.println("Enter EmployeeId: ");
				String employeeId = sc.next();

				sc.nextLine();

				System.out.println("Enter Employee name:");
				String employeeName = sc.nextLine();

				System.out.println("Enter Department:");
				String department = sc.nextLine();

				System.out.println("Enter Designation:");
				String designation = sc.nextLine();

				System.out.println("Enter salary:");
				double salary = sc.nextDouble();

				sc.nextLine();

				System.out.println("Enter Email:");
				String email = sc.nextLine();

				System.out.println("Enter Phone Number:");
				String number = sc.next();
				empList.add(new Employee(employeeId,employeeName,department,designation,salary,email,number));
			}
			break;
			
			case 2:

			System.out.println("Search Employee By Id: ");

			System.out.println("Enter EmployeeId:");
			String id = sc.next();
			boolean isFound = false;
			for(Employee e : empList) {
				if(e.getEmployeeId().equals(id)) {
					System.out.println(e.toString());
					isFound = true;
					break;
				}
			}
			if(!isFound) {
				System.out.println("Student does not exist ");
			}
			break;
			
			case 3:

			System.out.println("Remove Employee By Id: ");

			System.out.println("Enter Employee ID to delete: ");
			String empId = sc.next();
			Iterator<Employee> it = empList.iterator();
			boolean delete = false;

			while(it.hasNext()) {
				Employee emp = it.next();
				if(emp.getEmployeeId().equals(empId)) {
					it.remove();
					System.out.println("Employee Deleted Successfully!");
					delete = true;
					break;
				}
			}
			if(!delete) {
				System.out.println("Employee does not exist");
			}
			break;
			
			case 4:

			System.out.println("Display all Employees: ");

			for(Employee e : empList) {
				System.out.println(e);
			}
			break;
			
			case 5:

			System.out.println("Total Employees: ");
			System.out.println(empList.size());
			break;
			
			case 6:
				System.out.println("Thank You!");
			    System.exit(0);
			    break;

			}
		}
	}
}
