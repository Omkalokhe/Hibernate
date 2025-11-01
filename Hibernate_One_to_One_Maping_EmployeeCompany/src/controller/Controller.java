package controller;

import java.util.Scanner;

import service.EmployeeService;
import service.EmployeeServiceImpl;


public class Controller {
	public static void main(String[] args) {
		boolean flag = true;
		EmployeeService employee = new EmployeeServiceImpl();
		Scanner sc = new Scanner(System.in);
		while (flag) {
			System.out.println("|----------WELCOME----------|");
			System.out.println("1. Add Employee");
			System.out.println("2. Display Employee Details Using Eid");
			System.out.println("3. Display Company Details Using Eid");
			System.out.println("4. Update Employee Details Using Eid");
			System.out.println("5. Update Company Details Using Eid");
			System.out.println("6. Delete Employee Details Using Eid");
			System.out.println("7. Delete Company Details Using Eid");
			System.out.println("8. Exit");
			System.out.println("Enter Your Choice : ");
			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				employee.addEmployee();
				break;
			case 2:
				employee.displayEmployeeDetailsUsingeId();
				break;
			case 3:
				employee.displayCompanyDetailsUsingeId();
				break;
			case 4:
				employee.updateEmployeeDetailsUsingeId();
				break;
			case 5:
				employee.updateCompanyDetailsUsingeId();
				break;
			case 6:
				employee.deleteEmployeeDetailsUsingeId();
				break;
			case 7:
				employee.deleteCompanyDetailsUsingeId();
				break;
			case 8:
				flag = false;
				System.out.println("-----Thank You For Visiting-----");
				break;
			default:
				System.out.println("Invalid Choice Please Enter valid choice....!!!");
				break;
			}
		}
	}
}
