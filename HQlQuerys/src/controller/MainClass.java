package controller;

import java.util.Arrays;
import java.util.List;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Expression;

import javax.persistence.criteria.Root;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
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

//		getAllEmployee(sf);
//		getMinSalary(sf);
//		updateNameById(sf);
//		getEnameandEaddressBasedOnEid(sf);
		deleteEmployeeById(sf);
	}

	public static void getAllEmployee(SessionFactory sf) {

		// (Query)select * from employee;
		Session s = sf.openSession();

		Query<Employee> query = s.createQuery("from Employee");

		List<Employee> list = query.getResultList();

		System.out.println(list);

	}

	public static void getMinSalary(SessionFactory sf) {
		// (Query)select min(salary) from Employee;

		Session s = sf.openSession();

		Query<Integer> query = s.createQuery("select min(salary) from Employee");

		System.out.println(query.getSingleResult());

	}

	public static void updateNameById(SessionFactory sf) {

		// (Query) update employee set ename = "Omii" where eid = 1;

		Session s = sf.openSession();

		Query query = s.createQuery("update Employee set ename =:name where eid =:id");
		query.setParameter("name", "Omii");
		query.setParameter("id", 1);

		Transaction tx = s.beginTransaction();
		query.executeUpdate();

		tx.commit();

		System.out.println("Updated");

	}

	public static void getEnameandEaddressBasedOnEid(SessionFactory sf) {
		// (Query)getEnameandEaddressBasedOnEid
		Session s = sf.openSession();
		Query query = s.createQuery("select ename,eaddress from Employee where eid=1");
		Object[] result = (Object[]) query.getSingleResult();

		System.out.println("Name: " + result[0]);
		System.out.println("Address: " + result[1]);
	}

	// hql delete operation

	public static void deleteEmployeeById(SessionFactory sf) {
		Session s = sf.openSession();
		Query query = s.createQuery("delete from Employee where eid = :id");
		query.setParameter("id", 1); // you can change this ID dynamically

		Transaction tx = s.beginTransaction();
		query.executeUpdate();
		tx.commit();
		System.out.println("Employee Deleted");
	}

}
