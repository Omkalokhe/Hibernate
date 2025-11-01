package controller;

import java.util.Arrays;
import java.util.List;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Expression;

import javax.persistence.criteria.Root;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import config.HibernateConfig;
import entity.Employee;

public class MainClass {
	public static void main(String[] args) {

		SessionFactory sf = HibernateConfig.getSessionFactory();

		Session s = sf.openSession();
		Employee emp = new Employee();

		emp.seteName("Om");
		emp.seteAddress("pune");
		emp.setSalary(15000);
		

		s.save(emp);
		s.beginTransaction().commit();

		getAllEmployee(sf);

		getEmployeeByEid(sf);

		getMaxsalaryEmployee(sf);

		getEnameandEaddressOnEid(sf);

	}

	private static void getEnameandEaddressOnEid(SessionFactory sf) {

		// select ename,eaddress,esalary from employee where eid = 1;
		Session s = sf.openSession();

		CriteriaBuilder build = s.getCriteriaBuilder();

		CriteriaQuery<Object[]> query = build.createQuery(Object[].class);

		Root<Employee> root = query.from(Employee.class);

		query.multiselect(root.get("ename"), root.get("eaddress"), root.get("salary"))
				.where(build.equal(root.get("eid"), 1));

		Query<Object[]> querys = s.createQuery(query);

		Object[] Result = querys.getSingleResult();

		System.out.println(Arrays.toString(Result));
	}

	private static void getMaxsalaryEmployee(SessionFactory sf) {

		// (Query)select max(salary) from employee;

		Session s = sf.openSession();

		CriteriaBuilder build = s.getCriteriaBuilder();

		CriteriaQuery<Integer> query = build.createQuery(Integer.class);

		Root<Employee> root = query.from(Employee.class);

		Expression<Integer> maximum = build.max(root.get("salary"));

		query.select(maximum);

		Query<Integer> queries = s.createQuery(query);

		System.out.println(queries.getSingleResult());

	}

	private static void getEmployeeByEid(SessionFactory sf) {
		// (Query) select * from employee where eid = 1;
		Session s = sf.openSession();

		CriteriaBuilder build = s.getCriteriaBuilder();

		CriteriaQuery<Employee> query = build.createQuery(Employee.class);

		Root<Employee> root = query.from(Employee.class); // table get into root

		query.select(root).where(build.equal(root.get("eid"), 1));

		Query<Employee> queries = s.createQuery(query);

		System.out.println(queries.getSingleResult());

	}

	private static void getAllEmployee(SessionFactory sf) {

		// (Query)select * from Employee;
		Session s = sf.openSession();

		CriteriaBuilder build = s.getCriteriaBuilder();

		CriteriaQuery<Employee> query = build.createQuery(Employee.class);

		Root<Employee> root = query.from(Employee.class);

		query.select(root);

		Query<Employee> queries = s.createQuery(query);

		List<Employee> employee = queries.getResultList();

		System.out.println(employee);

	}
}
