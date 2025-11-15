package Service;

import java.util.List;
import java.util.Scanner;

import Dao.ServiceDao;
import Dao.ServiceDaoImpl;
import Entity.Address;
import Entity.Student;

public class ServiceImpl implements Service {
	Scanner sc = new Scanner(System.in);
	ServiceDao sDao = new ServiceDaoImpl();

	@Override
	public void createStudentWithAddress() {
		System.out.println("Enter the Number of StudentWithAddress u need to Add : ");
		int n = sc.nextInt();
		for (int i = 1; i <= n; i++) {
			Student stud = new Student();
			System.out.println("Enter Student Name : ");
			stud.setsName(sc.next());
			Address add = new Address();
			System.out.println("Enter Address : ");
			add.setaName(sc.next());
			add.setStudent(stud);
			stud.setAddress(add);
			sDao.createStudentWithAddressOfDao(stud, add);
		}

	}

	@Override
	public void createAddressWithStudent() {
		System.out.println("Enter the Number of AddressWithStudent u need to Add : ");
		int n = sc.nextInt();
		for (int i = 1; i <= n; i++) {
			Address add = new Address();
			System.out.println("Enter Address : ");
			add.setaName(sc.next());
			Student stud = new Student();
			System.out.println("Enter Student Name : ");
			stud.setsName(sc.next());
			add.setStudent(stud);
			stud.setAddress(add);
			sDao.createAddressWithStudentOfDao(stud, add);
		}

	}

	@Override
	public void createStudentOnly() {
		System.out.println("Enter the Number of Student u need to Add : ");
		int n = sc.nextInt();
		for (int i = 1; i <= n; i++) {
			Student stud = new Student();
			System.out.println("Enter Student Name : ");
			stud.setsName(sc.next());
			sDao.createStudentOnlyOfDao(stud);
		}
	}

	@Override
	public void createAddressOnly() {
		System.out.println("Enter the Number of AddressWithStudent u need to Add : ");
		int n = sc.nextInt();
		for (int i = 1; i <= n; i++) {
			Address add = new Address();
			System.out.println("Enter Address : ");
			add.setaName(sc.next());
			sDao.createAddressOnlyOfDao(add);
		}
	}

	@Override
	public void readAllDetails() {
		List<Student> AllDetailList = sDao.readAllDetailsOfDao();
		for (Student stud : AllDetailList) {
			System.out.println(stud);
		}
	}

	@Override
	public void readStudentDetailsUsingStudentId() {
		System.out.println("Enter Student ID u need to See Details : ");
		int id = sc.nextInt();
		Student student = sDao.readStudentDetailsUsingStudentIdOfDao(id);
		System.out.println("Student ID : " + student.getsId());
		System.out.println("Student Name : " + student.getsName());

	}

	@Override
	public void readAddresssDetailsUsingStudentId() {
		System.out.println("Enter Student ID u need to See Details : ");
		int id = sc.nextInt();
		Student student = sDao.readAddresssDetailsUsingStudentIdOfDao(id);
		System.out.println("Address Id : " + student.getAddress().getaID());
		System.out.println("Address : " + student.getAddress().getaName());

	}

	@Override
	public void readStudentDetailsUsingAddressId() {
		System.out.println("Enter Address ID u need to See Details : ");
		int id = sc.nextInt();
		Address address = sDao.readStudentDetailsUsingAddressIdOfDao(id);
		System.out.println("Student ID : " + address.getStudent().getsId());
		System.out.println("Student Name : " + address.getStudent().getsName());
	}

	@Override
	public void readAddresssDetailsUsingAddressId() {
		System.out.println("Enter Student ID u need to See Details : ");
		int id = sc.nextInt();
		Address address = sDao.readAddresssDetailsUsingAddressIdOfDao(id);
		System.out.println("Address Id : " + address.getaID());
		System.out.println("Address : " + address.getaName());

	}

	@Override
	public void updateAllDetails() {
		System.out.println("Enter student Id u need to update details ");
		int id = sc.nextInt();
		Student student = sDao.readStudentDetailsUsingStudentIdOfDao(id);
		System.out.println("Enter student name u need to update");
		student.setsName(sc.next());
		Address address = student.getAddress();
		System.out.println("Enter Address name u need to update");
		address.setaName(sc.next());
		student.setAddress(address);

		sDao.updateAllDetailsOfDao(student);
	}

	@Override
	public void updateStudentDetailsUsingStudentId() {
		System.out.println("Enter student Id u need to update details ");
		int id = sc.nextInt();
		Student student = sDao.readStudentDetailsUsingStudentIdOfDao(id);
		System.out.println("Enter student name u need to update");
		student.setsName(sc.next());
		sDao.updateStudentDetailsUsingStudentIdOfDao(student);

	}

	@Override
	public void updateAddresssDetailsUsingStudentId() {
		System.out.println("Enter student Id u need to update details ");
		int id = sc.nextInt();
		Student student = sDao.readStudentDetailsUsingStudentIdOfDao(id);
		Address address = student.getAddress();
		System.out.println("Enter Address name u need to update");
		address.setaName(sc.next());
		student.setAddress(address);
		sDao.updateAddresssDetailsUsingStudentIdOfDao(student);
	}

	@Override
	public void updateStudentDetailsUsingAddressId() {
		System.out.println("Enter Address Id u need to update details ");
		int id = sc.nextInt();
		Address address = sDao.readStudentDetailsUsingAddressIdOfDao(id);
		Student student = address.getStudent();
		System.out.println("Enter student name u need to update");
		student.setsName(sc.next());
		address.setStudent(student);
		sDao.updateStudentDetailsUsingAddressIdOfDao(address);

	}

	@Override
	public void updateAddresssDetailsUsingAddressId() {
		System.out.println("Enter Address Id u need to update details ");
		int id = sc.nextInt();
		Address address = sDao.readStudentDetailsUsingAddressIdOfDao(id);
		System.out.println("Enter Address name u need to update");
		address.setaName(sc.next());
		sDao.updateStudentDetailsUsingAddressIdOfDao(address);
	}

	@Override
	public void deleteAllDetails() {
		System.out.println("Enter Student Id u need to Delete the Details");
		int id=sc.nextInt();
		Student student = sDao.readStudentDetailsUsingStudentIdOfDao(id);
		sDao.deleteAllDetailsOfDao(student);
	}

	@Override
	public void deleteStudentDetailsUsingStudentId() {
		System.out.println("Enter Student Id u need to Delete the Details");
		int id=sc.nextInt();
		Student student = sDao.readStudentDetailsUsingStudentIdOfDao(id);
		Address address = student.getAddress();
		address.setStudent(null);
		student.setAddress(null);
		sDao.deleteStudentDetailsUsingStudentIdOfDao(student,address);
	}

	@Override
	public void deleteAddresssDetailsUsingStudentId() {
		System.out.println("Enter Student Id u need to Delete the Details");
		int id=sc.nextInt();
		Student student = sDao.readStudentDetailsUsingStudentIdOfDao(id);
		Address address = student.getAddress();
		address.setStudent(null);
		student.setAddress(null);
		sDao.deleteAddresssDetailsUsingStudentIdOfDao(student, address);
	}

	@Override
	public void deleteStudentDetailsUsingAddressId() {
		System.out.println("Enter Address Id u need to update details ");
		int id = sc.nextInt();
		Address address = sDao.readStudentDetailsUsingAddressIdOfDao(id);
		Student student = address.getStudent();
		student.setAddress(null);
		address.setStudent(null);
		sDao.deleteStudentDetailsUsingAddressIdOfDao(student, address);
	}

	@Override
	public void deleteAddresssDetailsUsingAddressId() {
		System.out.println("Enter Address Id u need to update details ");
		int id = sc.nextInt();
		Address address = sDao.readStudentDetailsUsingAddressIdOfDao(id);
		Student student = address.getStudent();
		student.setAddress(null);
		address.setStudent(null);
		sDao.deleteAddresssDetailsUsingAddressIdOfDao(student, address);

	}

	@Override
	public void addExistingStudentToAddress() {
		System.out.println("Enter Student ID u need to assign the Address");
		int id=sc.nextInt();
		Student student = sDao.readStudentDetailsUsingStudentIdOfDao(id);
		Address address = student.getAddress();
		if(address ==null) {
			 address=new Address();
		}
		System.out.println("Enter Address u need to Set to Student : ");
		address.setaName(sc.next());
		student.setAddress(address);
		sDao.addExistingStudentToAddressOfDao(student);
	}

	@Override
	public void addExistingAddressTOStudent() {
		System.out.println("Enter Address ID u need to assign the Student");
		int id=sc.nextInt();
		Address address = sDao.readAddresssDetailsUsingAddressIdOfDao(id);
		Student student = address.getStudent();
		if(student==null) {
			student=new Student();
		}
		System.out.println("Enter Student u need to Set to Address");
		student.setsName(sc.next());
		student.setAddress(address);
		address.setStudent(student);
		sDao.addExistingAddressTOStudentOfDao(student,address);
	}

}
