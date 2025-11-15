package Controller;

import java.util.Scanner;

import Service.Service;
import Service.ServiceImpl;

public class MainController {
	public static void main(String[] args) {
		Service service = new ServiceImpl();
		Scanner sc = new Scanner(System.in);
		boolean flag = true;
		while (flag) {
			System.out.println("----------WELCOME----------");
			System.out.println("1. Create Student With Address");
			System.out.println("2. Create Address With Student");
			System.out.println("3. Create Student Only");
			System.out.println("4. Create Address Only");
			System.out.println("5. Display All Details");
			System.out.println("6. Display Student Details Using Student Id");
			System.out.println("7. Display Addresss Details Using Student Id");
			System.out.println("8. Display Student Details Using Address Id");
			System.out.println("9. Display Addresss Details Using Address Id");
			System.out.println("10. Update All Details");
			System.out.println("11. Update Student Details Using Student Id");
			System.out.println("12. Update Addresss Details Using Student Id");
			System.out.println("13. Update Student Details Using Address Id");
			System.out.println("14. Update Addresss Details Using Address Id");
			System.out.println("15. Delete All Details");
			System.out.println("16. Delete Student Details Using Student Id");
			System.out.println("17. Delete Addresss Details Using Student Id");
			System.out.println("18. Delete Student Details Using Address Id");
			System.out.println("19. Delete Addresss Details Using Address Id");
			System.out.println("20. Add Existing Student To Address");
			System.out.println("21. Add Existing Address To Student");
			System.out.println("22.Exit...!!!\n");
			System.out.println("Enter your Choice");
			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				service.createStudentWithAddress();
				break;
			case 2:
				service.createAddressWithStudent();
				break;
			case 3:
				service.createStudentOnly();
				break;
			case 4:
				service.createAddressOnly();
				break;
			case 5:
				service.readAllDetails();
				break;
			case 6:
				service.readStudentDetailsUsingStudentId();
				break;
			case 7:
				service.readAddresssDetailsUsingStudentId();
				break;
			case 8:
				service.readStudentDetailsUsingAddressId();
				break;
			case 9:
				service.readAddresssDetailsUsingAddressId();
				break;
			case 10:
				service.updateAllDetails();
				break;
			case 11:
				service.updateStudentDetailsUsingStudentId();
				break;
			case 12:
				service.updateAddresssDetailsUsingStudentId();
				break;
			case 13:
				service.updateStudentDetailsUsingAddressId();
				break;
			case 14:
				service.updateAddresssDetailsUsingAddressId();
				break;
			case 15:
				service.deleteAllDetails();
				break;
			case 16:
				service.deleteStudentDetailsUsingStudentId();
				break;
			case 17:
				service.deleteAddresssDetailsUsingStudentId();
				break;
			case 18:
				service.deleteStudentDetailsUsingAddressId();
				break;
			case 19:
				service.deleteAddresssDetailsUsingAddressId();
				break;
			case 20:
				service.addExistingStudentToAddress();
				break;
			case 21:
				service.addExistingAddressTOStudent();
				break;
			case 22:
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
