package com.studentApp;

public class Main {

	public static void main(String[] args) {
		System.out.println("Welcome to Student Management System");
		
		
		Student s1 = new Student("Alice", 20, "S1");
		System.out.println(s1);
		System.out.println("-----------------------------");
		s1.printStudentInfo();
		

	}

}
