package Dao;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import config.HibernateConfig;
import entity.Department;
import entity.Employee;

public class EmployeeServiceDaoImpl implements EmployeeServiceDao {
	SessionFactory sf = HibernateConfig.getSessionFactory();
	Scanner sc = new Scanner(System.in);
	Session s = sf.openSession();

	@Override
	public void addDepartmentWithEmployeeDao(Department dept) {

		s.saveOrUpdate(dept);
		s.beginTransaction().commit();
		System.out.println("Department Added Successfully");
	}

	@Override
	public void addDepartmentOnlyDao(Department dept) {

		s.saveOrUpdate(dept);
		s.beginTransaction().commit();
		System.out.println("Department Added Successfully");
	}

	@Override
	public void addEmployeeOnlyDao(Employee emp) {

		s.saveOrUpdate(emp);
		s.beginTransaction().commit();
		System.out.println("Employee Added Successfully");
	}

	@Override
	public List<Department> displayAllDetailsDao() {

		Query query = s.createQuery("from Department");
		List<Department> resultList = query.getResultList();
		return resultList;
	}

	@Override
	public Department displayEmployeeDetailsUsingDepartmentIdDao(int id) {

		Department dept = s.get(Department.class, id);
		return dept;
	}

	@Override
	public Department displayDepartmentDetailsUsingDepartmentIdDao(int id) {

		Department dept = s.get(Department.class, id);
		return dept;
	}

	@Override
	public void updateAllDetailsDao(Department dept) {
		Transaction beginTransaction = s.beginTransaction();
		s.update(dept);
		beginTransaction.commit();
		System.out.println("Details Updated Successfully");
	}

	@Override
	public void updateEmployeeDetailsUsingDepartmentIdDao(Department dept) {
		Transaction beginTransaction = s.beginTransaction();
		s.update(dept);
		beginTransaction.commit();
		System.out.println("Details Updated Successfully");
	}

	@Override
	public void updateDepartmentDetailsUsingDepartmentIdDao(Department dept) {
		Transaction beginTransaction = s.beginTransaction();
		s.update(dept);
		beginTransaction.commit();
		System.out.println("Details Updated Successfully");

	}

	@Override
	public void deleteAllDetailsDao(Department dept) {
		s.delete(dept);
		s.beginTransaction().commit();
		System.out.println("Details Deleted Successfully");
	}

	@Override
	public void deleteEmployeeDetailsUsingDepartmentIdDao(Department dept, Employee emp) {
		s.delete(emp);
		s.update(dept);
		s.beginTransaction().commit();
		System.out.println("Details Deleted Successfully");
	}

	@Override
	public void deleteDepartmentDetailsUsingDepartmentIdDao(Department dept) {
		s.delete(dept);
		s.beginTransaction().commit();
		System.out.println("Details Deleted Successfully");
	}

}
