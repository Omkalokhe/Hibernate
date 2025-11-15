package Controller;

import java.util.Scanner;

import Service.CourseService;
import Service.CourseServiceImpl;

public class CourseController {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		CourseService cs = new CourseServiceImpl();
		boolean flag = true;
		while (flag) {
			System.out.println("----------WELCOME----------");
			System.out.println("1.Add Course Details");
			System.out.println("2.Display Course Details");
			System.out.println("3.Add Faculty Details");
			System.out.println("4.Display Faculty Details");
			System.out.println("5.Add Batch Details");
			System.out.println("6.Display Batch Details");
			System.out.println("7.Add Student Details");
			System.out.println("8.Display Student Details");
			System.out.println("9.Exit...!!!\n");
			System.out.println("Enter your Choice");
			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				cs.addCourse();
				break;
			case 2:
				cs.displayCourse();
				break;
			case 3:
				cs.addFaculty();
				break;
			case 4:
				cs.displayFaculty();
				break;
			case 5:
				cs.addBatch();
				break;
			case 6:
				cs.displayBatch();
				break;
			case 7:
				cs.addStudent();
				break;
			case 8:
				cs.displayStudent();
				
				break;
			case 9:
				flag = false;
				System.out.println("Thanks for Visiting");
				break;
			default:
				System.out.println("Invalid Choice Please Re-Enter....!!");
				break;
			}
		}
	}
}
