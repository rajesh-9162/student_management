package com.indravex.student;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class UseStudent {
	public static void main(String[] args) {
		List<Student> studentList = new ArrayList<>();

		Scanner sc = new Scanner(System.in);

		while (true) {

			System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
			System.out.println("1. Add Student");
			System.out.println("2. Display Students");
			System.out.println("3. Search Student by ID");
			System.out.println("4. Update Student Marks");
			System.out.println("5. Delete Student");
			System.out.println("6. Exit");
			System.out.print("Enter Choice: ");

			int choice = sc.nextInt();
			sc.nextLine();

			switch(choice) {

			case 1:
				System.out.println("Enter Total no of students: ");
				int n = sc.nextInt();
				for(int i=0;i<n;i++) {
					System.out.println("Enter StudentID: ");
					String id = sc.next();

					sc.nextLine();
					System.out.println("Enter Student Name: ");
					String name = sc.nextLine();

					System.out.println("Enter Marks: ");
					double marks = sc.nextDouble();
					studentList.add(new Student(id,name,marks));
				}
				break;

			case 2:
				System.out.println("Display Students");
				for(Student list : studentList) {
					System.out.println(list);
				}
				break;

			case 3:
				System.out.println("Search Student by StudentID: ");

				System.out.println("Enter SearchID: ");
				String searchId = sc.next();

				boolean isFound = false;

				for(Student student : studentList) {
					if(student.getStudentId().equals(searchId)){
						System.out.println("Student Found");
						System.out.println(student.toString());
						isFound = true;
						break;
					}
				}
				if(!isFound) {
					System.out.println("Student not Found!!!");
				}
				break;

			case 4:
				System.out.println("Update Student Marks: ");

				System.out.println("Enter StudenID: ");
				String studentId = sc.next();

				boolean found = false;

				for(Student s : studentList) {
					if(s.getStudentId().equals(studentId)) {
						System.out.println("Enter updated marks: ");
						double updatedMarks = sc.nextDouble();
						s.setMarks(updatedMarks);
						System.out.println(s.toString());
						found = true;
						break;
					}
				}
				if(!found) {
					System.out.println("StudentID not found so not update the marks");
				}
				break;

			case 5:
				System.out.println("Delete Student Records: ");

				System.out.println("Enter StudentId:");
				String stuId = sc.next();
				
				boolean deleted = false;

				Iterator<Student> it = studentList.iterator();

				while(it.hasNext()) {
					Student s = it.next();

					if(s.getStudentId().equals(stuId)) {
						it.remove();
						System.out.println("Student Deleted");
						System.out.println(s);
						deleted = true;
						break;
					}
				}
				if(!deleted) {
					System.out.println("Student not Found");
				}
				break;

			case 6:
				System.out.println("Thank You!");
				System.exit(0);
				break;
			}
		}
	}
}
