package service;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import Dao.EmployeeServiceDao;
import Dao.EmployeeServiceDaoImpl;
import entity.Department;
import entity.Employee;

public class EmployeeServiceImpl implements EmpolyeeService {

	Scanner sc = new Scanner(System.in);
	EmployeeServiceDao daoObj = new EmployeeServiceDaoImpl();

	@Override
	public void addDepartmentWithEmployee() {
		System.out.println("Enter Number of Department u need to Add");
		int n = sc.nextInt();
		for (int i = 1; i <= n; i++) {
			Department dept = new Department();
			System.out.println("Enter Department Name");
			dept.setdName(sc.next());
			System.out.println("Enter Number of Employee u need to add");
			int eCount = sc.nextInt();
			List<Employee> empList = new ArrayList<Employee>();
			for (int j = 1; j <= eCount; j++) {
				Employee emp = new Employee();
				System.out.println("Enter Employee Name");
				emp.setEmpName(sc.next());
				empList.add(emp);
			}
			dept.setEmployeeList(empList);
			daoObj.addDepartmentWithEmployeeDao(dept);
		}

	}

	@Override
	public void addDepartmentOnly() {
		System.out.println("Enter Number of Department u need to Add");
		int n = sc.nextInt();
		for (int i = 1; i <= n; i++) {
			Department dept = new Department();
			System.out.println("Enter Department Name");
			dept.setdName(sc.next());
			daoObj.addDepartmentOnlyDao(dept);
		}
	}

	@Override
	public void addEmployeeOnly() {
		System.out.println("Enter Number of Employee u need to add");
		int eCount = sc.nextInt();
		for (int j = 1; j <= eCount; j++) {
			Employee emp = new Employee();
			System.out.println("Enter Employee Name");
			emp.setEmpName(sc.next());
			daoObj.addEmployeeOnlyDao(emp);
		}
	}

	@Override
	public void displayAllDetails() {
		List<Department> allDetails = daoObj.displayAllDetailsDao();
		for (Department dept : allDetails) {
			System.out.println(dept);
		}
	}

	@Override
	public void displayEmployeeDetailsUsingDepartmentId() {
		boolean flag = true;
		while (flag) {
			System.out.println("Enter Department ID u need to Diaplay Details");
			int id = sc.nextInt();
			Department dept = daoObj.displayEmployeeDetailsUsingDepartmentIdDao(id);
			if (dept != null) {
				System.out.println("Employee Details : ");
				List<Employee> employeeList = dept.getEmployeeList();
				for (Employee employee : employeeList) {
					System.out.println(employee);
				}
				flag = false;
				break;
			} else {
				System.out.println("Department Is Not Present Or Incorrect ID");
			}
		}
	}

	@Override
	public void displayDepartmentDetailsUsingDepartmentId() {
		boolean flag = true;
		while (flag) {
			System.out.println("Enter Department ID u need to Diaplay Details");
			int id = sc.nextInt();
			Department dept = daoObj.displayDepartmentDetailsUsingDepartmentIdDao(id);
			if (dept != null) {
				System.out.println("Department Details : ");
				System.out.println("Department ID : " + dept.getdId());
				System.out.println("Department Name : " + dept.getdName());
				flag = false;
				break;
			} else {
				System.out.println("Department Is Not Present Or Incorrect ID");
			}
		}

	}

	@Override
	public void updateAllDetails() {
		boolean flag = true;
		while (flag) {
			System.out.println("Enter Department ID u need to Update Details");
			int id = sc.nextInt();
			Department dept = daoObj.displayDepartmentDetailsUsingDepartmentIdDao(id);
			if (dept != null) {
				while (flag) {
					System.out.println("1. Update Department Name");
					System.out.println("2. Update Employee Name");
					System.out.println("3. Exit");
					System.out.println("Enter your Choice");
					int choice = sc.nextInt();
					switch (choice) {
					case 1:
						System.out.println("Enter Name of Department u need to update");
						dept.setdName(sc.next());
						daoObj.updateAllDetailsDao(dept);
						break;
					case 2:
						System.out.println("Enter Employee ID u need to Update Details");
						int eId = sc.nextInt();
						List<Employee> employeeList = dept.getEmployeeList();
						for (Employee employee : employeeList) {
							if (employee.getEmpId() == eId) {
								System.out.println("Enter Employee Name u Need to Update");
								employee.setEmpName(sc.next());
								employeeList.add(employee);
								dept.setEmployeeList(employeeList);
								break;
							}
						}
						daoObj.updateAllDetailsDao(dept);
						break;
					case 3:
						flag = false;
						System.out.println("Exit From Update Menu");
					default:
						System.out.println("Invalid Choice Please Correct Choice");
						break;
					}
				}
			} else {
				System.out.println("Department Is Not Present Or Incorrect ID");
			}
		}
	}

	@Override
	public void updateEmployeeDetailsUsingDepartmentId() {
		boolean flag = true;
		while (flag) {
			System.out.println("Enter Department ID u need to Update Details");
			int id = sc.nextInt();
			Department dept = daoObj.displayDepartmentDetailsUsingDepartmentIdDao(id);
			if (dept != null) {
				System.out.println("Enter Employee ID u need to Update Details");
				int eId = sc.nextInt();
				List<Employee> employeeList = dept.getEmployeeList();
				for (Employee employee : employeeList) {
					if (employee.getEmpId() == eId) {
						System.out.println("Enter Employee Name u Need to Update");
						employee.setEmpName(sc.next());
						employeeList.add(employee);
						dept.setEmployeeList(employeeList);
						daoObj.updateEmployeeDetailsUsingDepartmentIdDao(dept);
						flag = false;
						break;
					}
				}

			} else {
				System.out.println("Department Is Not Present Or Incorrect ID");
			}
		}
	}

	@Override
	public void updateDepartmentDetailsUsingDepartmentId() {
		boolean flag = true;
		while (flag) {
			System.out.println("Enter Department ID u need to Update Details");
			int id = sc.nextInt();
			Department dept = daoObj.displayDepartmentDetailsUsingDepartmentIdDao(id);
			if (dept != null) {
				System.out.println("Enter Name of Department u need to update");
				dept.setdName(sc.next());
				daoObj.updateDepartmentDetailsUsingDepartmentIdDao(dept);
				flag = false;
				break;
			} else {
				System.out.println("Department Is Not Present Or Incorrect ID");
			}
		}
	}

	@Override
	public void deleteAllDetails() {
		System.out.println("Enter the Department Id u need to Delete All Detalis");
		int id = sc.nextInt();
		Department dept = daoObj.displayDepartmentDetailsUsingDepartmentIdDao(id);
		daoObj.deleteAllDetailsDao(dept);
	}

	@Override
	public void deleteEmployeeDetailsUsingDepartmentId() {
		boolean flag = true;
		while (flag) {
			System.out.println("Enter the Department Id u need to Delete All Detalis");
			int id = sc.nextInt();
			Department dept = daoObj.displayDepartmentDetailsUsingDepartmentIdDao(id);
			List<Employee> employeeList = dept.getEmployeeList();
			Employee emp = null;
			if (dept != null) {
				System.out.println("Enter Employee Id u Need to Delete");
				int eId = sc.nextInt();
				for (Employee employee : employeeList) {
					if (employee.getEmpId() == eId) {
						emp = employee;
						flag = false;
						break;
					}
				}
				employeeList.remove(emp);
				dept.setEmployeeList(employeeList);
				daoObj.deleteEmployeeDetailsUsingDepartmentIdDao(dept,emp);
			}
		}
	}

	@Override
	public void deleteDepartmentDetailsUsingDepartmentId() {
		boolean flag = true;
		while (flag) {
			System.out.println("Enter the Department Id u need to Delete All Detalis");
			int id = sc.nextInt();
			Department dept = daoObj.displayDepartmentDetailsUsingDepartmentIdDao(id);
			if (dept != null) {
				dept.setEmployeeList(null);
				daoObj.deleteDepartmentDetailsUsingDepartmentIdDao(dept);
				flag = false;
				break;
			}
		}

	}

}
