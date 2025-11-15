package Dao;

import java.util.List;

import entity.Department;
import entity.Employee;

public interface EmployeeServiceDao {
	public void addDepartmentWithEmployeeDao(Department dept);

	public void addDepartmentOnlyDao(Department dept);

	public void addEmployeeOnlyDao(Employee emp);

	public List<Department> displayAllDetailsDao();

	public Department displayEmployeeDetailsUsingDepartmentIdDao(int id);

	public Department displayDepartmentDetailsUsingDepartmentIdDao(int id);

	public void updateAllDetailsDao(Department dept);

	public void updateEmployeeDetailsUsingDepartmentIdDao(Department dept);

	public void updateDepartmentDetailsUsingDepartmentIdDao(Department dept);

	public void deleteAllDetailsDao(Department dept);

	public void deleteEmployeeDetailsUsingDepartmentIdDao(Department dept,Employee emp);

	public void deleteDepartmentDetailsUsingDepartmentIdDao(Department dept);
}
