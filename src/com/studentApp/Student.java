package com.studentApp;

import java.util.ArrayList;
import java.util.List;

public class Student {

	private String name;
	private int age;
	private String StudentID;
	private List<String> courses;

	public Student(String name, int age, String studentID) {

		if (validateAge(age)) {
			this.name = name;
			this.age = age;
			this.StudentID = studentID;

			courses = new ArrayList<String>();
		}
	}

	public void enrollCourse(String course) {
		courses.add(course);
	}

	public void printStudentInfo() {
		System.out.println("Student Information:");
		
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
		System.out.println("Student ID: " + StudentID);
		System.out.println("Courses: " + courses);
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", StudentID=" + StudentID + ", courses=" + courses + "]";
	}

	public boolean validateAge(int age) {
		if (age >=19 && age <= 35) {
			return true;
		} else {
			System.err.println("Invalid age. Age must be between 19 and 35.");
			return false;
		}
		
	}

}
