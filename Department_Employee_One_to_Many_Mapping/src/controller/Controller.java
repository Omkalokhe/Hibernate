package controller;

import java.util.Scanner;

import service.EmployeeServiceImpl;
import service.EmpolyeeService;

public class Controller {
	public static void main(String[] args) {
		boolean flag = true;
		EmpolyeeService dept = new EmployeeServiceImpl();
		Scanner sc = new Scanner(System.in);
		while (flag) {
			System.out.println("|----------WELCOME----------|");
			System.out.println("1. Add Department With Employee Details");
			System.out.println("2. Add Department Only");
			System.out.println("3. Add Employee Only");
			System.out.println("4. Display All Details");
			System.out.println("5. Display Employee Details Using Department ID");
			System.out.println("6. Display Department Details Using Department ID");
			System.out.println("7. Update All Details");
			System.out.println("8. Update Employee Details Using Department ID");
			System.out.println("9. Update Department Details Using Department ID");
			System.out.println("10. Delete All Details");
			System.out.println("11. Delete Employee Details Using Department ID");
			System.out.println("12. Delete Department Details Using Department ID");
			System.out.println("13. Exit...!!!");
			System.out.println("Enter Your Choice : ");
			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				dept.addDepartmentWithEmployee();
				break;
			case 2:
				dept.addDepartmentOnly();
				break;
			case 3:
				dept.addEmployeeOnly();
				break;
			case 4:
				dept.displayAllDetails();
				break;
			case 5:
				dept.displayEmployeeDetailsUsingDepartmentId();
				break;
			case 6:
				dept.displayDepartmentDetailsUsingDepartmentId();
				break;
			case 7:
				dept.updateAllDetails();
				break;
			case 8:
				dept.updateEmployeeDetailsUsingDepartmentId();
				break;
			case 9:
				dept.updateDepartmentDetailsUsingDepartmentId();
				break;
			case 10:
				dept.deleteAllDetails();
				break;
			case 11:
				dept.deleteEmployeeDetailsUsingDepartmentId();
				break;
			case 12:
				dept.deleteDepartmentDetailsUsingDepartmentId();
				break;
			case 13:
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
