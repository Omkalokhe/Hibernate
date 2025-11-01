package controller;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

import config.HibernateConfig;
import entity.Employee;

public class EmployeeController {
	public static void main(String[] args) {
		SessionFactory sf = HibernateConfig.getSessionFactory();
		Session s = sf.openSession();
		Employee emp=new Employee();
		emp.seteName("Dipa");
		emp.seteAddress("Pune");
		emp.setSalary(105520.250);
//		s.save(emp);
//		s.beginTransaction().commit();
		
		
		//HQl
//		Query query = s.createNamedQuery("getAllEmployee");
//		System.out.println(query.getResultList());
//		
//		Query updatequery = s.createNamedQuery("updateNameByEid");
//		updatequery.setParameter("name", "Omm");
//		updatequery.setParameter("id", 1);
//		
//		Transaction tx =s.beginTransaction();
//		updatequery.executeUpdate();
//		tx.commit();
		
		
		//SQL
//		NativeQuery namedNativeQuery = s.getNamedNativeQuery("getEmployee");
//		List list=namedNativeQuery.getResultList();
//		System.out.println(list);
		Transaction tx =s.beginTransaction();
		NativeQuery namedNativeQueryUpdate = s.getNamedNativeQuery("updateNameByEidNative");
		namedNativeQueryUpdate.setParameter(1, "Dipali");
		namedNativeQueryUpdate.setParameter(2, 3);
		
		namedNativeQueryUpdate.executeUpdate();
		tx.commit();
	}
}
