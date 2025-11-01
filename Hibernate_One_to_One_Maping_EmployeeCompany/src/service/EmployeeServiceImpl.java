package service;

import java.util.Iterator;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import config.EmployeeConfig;
import entity.Company;
import entity.Employee;

public class EmployeeServiceImpl implements EmployeeService {

	SessionFactory sf = EmployeeConfig.getSessionFactory();
	Scanner sc = new Scanner(System.in);

	@Override
	public void addEmployee() {
		Session s = sf.openSession();
		System.out.println("Enter Number of Employee u need to Add : ");
		int n = sc.nextInt();
		for (int i = 1; i <= n; i++) {
			Employee emp = new Employee();
			System.out.println("Enter Employee Name");
			emp.seteName(sc.next());
			System.out.println("Enter Employee Address");
			emp.seteAddress(sc.next());
			System.out.println("Enter Employee Age");
			emp.seteAge(sc.nextInt());
			System.out.println("Enter Employee Salary");
			emp.setSalary(sc.nextDouble());
			System.out.println("Enter Employee Role");
			emp.seteRole(sc.next());
			Company cmp = new Company();
			System.out.println("Enter Company Name");
			cmp.setCmpName(sc.next());
			System.out.println("Enter Company Address");
			cmp.setCmpAdddress(sc.next());
			System.out.println("Enter Comapny Type");
			cmp.setCmpType(sc.next());
			System.out.println("Enter Comapny Pincode");
			cmp.setCmpPincode(sc.nextInt());
			emp.setCompany(cmp);

			s.save(emp);
			s.beginTransaction().commit();
			System.out.println("Employee Save Successfully");

		}

	}

	@Override
	public void displayEmployeeDetailsUsingeId() {
		Session s = sf.openSession();
		System.out.println("Enter Employee Id u need to see detalis ");
		int id = sc.nextInt();
		Employee emp = s.get(Employee.class, id);
		if (emp != null) {
			System.out.println(emp);
		} else {
			System.out.println("Invalid Employee Id");
		}

	}

	@Override
	public void displayCompanyDetailsUsingeId() {
		Session s = sf.openSession();
		System.out.println("Enter Employee Id u need to see detalis ");
		int id = sc.nextInt();
		Employee emp = s.get(Employee.class, id);
		if (emp != null) {
			System.out.println("Company ID :" + emp.getCompany().getCmpId());
			System.out.println("Company Name :" + emp.getCompany().getCmpName());
		} else {
			System.out.println("Invalid Employee Id");
		}

	}

	@Override
	public void updateEmployeeDetailsUsingeId() {

	}

	@Override
	public void updateCompanyDetailsUsingeId() {
		// TODO Auto-generated method stub

	}

	@Override
	public void deleteEmployeeDetailsUsingeId() {
		Session s = sf.openSession();
		System.out.println("Enter Employee Id u need to Delete Data ");
		int id = sc.nextInt();
		Employee emp = s.get(Employee.class, id);
		if (emp != null) {
			emp.setCompany(null);
			s.delete(emp);
			s.beginTransaction().commit();
			System.out.println("Employee deleted Successfully");
		} else {
			System.out.println("Invalid Employee Id");
		}

	}

	@Override
	public void deleteCompanyDetailsUsingeId() {
		Session s = sf.openSession();
		System.out.println("Enter Employee Id u need to Delete Data ");
		int id = sc.nextInt();
		Employee emp = s.get(Employee.class, id);
		if (emp != null) {
			Company cmp = emp.getCompany();
			s.delete(cmp);
			s.beginTransaction().commit();
			System.out.println("Company deleted Successfully");
		} else {
			System.out.println("Invalid Employee Id");
		}
	}

}
