package Dao;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import Configuration.HibernateConfig;
import Entity.Address;
import Entity.Student;

public class ServiceDaoImpl implements ServiceDao {

	SessionFactory sf = HibernateConfig.getSessionFactory();

	@Override
	public void createStudentWithAddressOfDao(Student stud, Address add) {
		Session s = sf.openSession();
		s.save(stud);
//		s.save(add);
		s.beginTransaction().commit();
		System.out.println("Student with Address Added Successfully");
	}

	@Override
	public void createAddressWithStudentOfDao(Student stud, Address add) {
		Session s = sf.openSession();
//		s.save(stud);
		s.save(add);
		s.beginTransaction().commit();
		System.out.println("Address with Student Added Successfully");
	}

	@Override
	public void createStudentOnlyOfDao(Student stud) {
		Session s = sf.openSession();
		s.save(stud);
		s.beginTransaction().commit();
		System.out.println("Student Added Successfully");

	}

	@Override
	public void createAddressOnlyOfDao(Address add) {
		Session s = sf.openSession();
		s.save(add);
		s.beginTransaction().commit();
		System.out.println("Address Added Successfully");
	}

	@Override
	public List readAllDetailsOfDao() {
		Session s = sf.openSession();
		Query<Student> query = s.createQuery("from Student");
		List<Student> DetailList = query.getResultList();
		return DetailList;
	}

	@Override
	public Student readStudentDetailsUsingStudentIdOfDao(int id) {
		Session s = sf.openSession();
		Student student = s.get(Student.class, id);
		return student;
	}

	@Override
	public Student readAddresssDetailsUsingStudentIdOfDao(int id) {
		Session s = sf.openSession();
		Student student = s.get(Student.class, id);
		return student;

	}

	@Override
	public Address readStudentDetailsUsingAddressIdOfDao(int id) {
		Session s = sf.openSession();
		Address address = s.get(Address.class, id);
		return address;

	}

	@Override
	public Address readAddresssDetailsUsingAddressIdOfDao(int id) {
		Session s = sf.openSession();
		Address address = s.get(Address.class, id);
		return address;

	}

	@Override
	public void updateAllDetailsOfDao(Student stud) {
		Session s = sf.openSession();
		Transaction tranx = s.beginTransaction();
		s.update(stud);
		tranx.commit();
		System.out.println("Details Updated Successfully");
	}

	@Override
	public void updateStudentDetailsUsingStudentIdOfDao(Student stud) {
		Session s = sf.openSession();
		Transaction tranx = s.beginTransaction();
		s.update(stud);
		tranx.commit();
		System.out.println("Student Details Updated Successfully");
	}

	@Override
	public void updateAddresssDetailsUsingStudentIdOfDao(Student stud) {
		Session s = sf.openSession();
		Transaction tranx = s.beginTransaction();
		s.update(stud);
		tranx.commit();
		System.out.println("Address Details Updated Successfully");

	}

	@Override
	public void updateStudentDetailsUsingAddressIdOfDao(Address address) {
		Session s = sf.openSession();
		Transaction tranx = s.beginTransaction();
		s.update(address);
		tranx.commit();
		System.out.println("Address Details Updated Successfully");

	}

	@Override
	public void updateAddresssDetailsUsingAddressIdOfDao(Address address) {
		Session s = sf.openSession();
		Transaction tranx = s.beginTransaction();
		s.update(address);
		tranx.commit();
		System.out.println("Address Details Updated Successfully");

	}

	@Override
	public void deleteAllDetailsOfDao(Student stud) {
		Session s = sf.openSession();
		s.delete(stud);
		s.beginTransaction().commit();
		System.out.println("Details Deleted Successfully");
	}

	@Override
	public void deleteStudentDetailsUsingStudentIdOfDao(Student stud, Address address) {
		Session s = sf.openSession();
		s.delete(stud);
//		s.saveOrUpdate(address);
		s.beginTransaction().commit();
		System.out.println("Student Details Deleted Successfully");
	}

	@Override
	public void deleteAddresssDetailsUsingStudentIdOfDao(Student stud, Address address) {
		Session s = sf.openSession();
		s.delete(address);
		s.update(stud);
		s.beginTransaction().commit();
		System.out.println("Address Details Deleted Successfully");

	}

	@Override
	public void deleteStudentDetailsUsingAddressIdOfDao(Student stud, Address address) {
		Session s = sf.openSession();
		s.delete(stud);
		s.beginTransaction().commit();
		System.out.println("Student Details Deleted Successfully");

	}

	@Override
	public void deleteAddresssDetailsUsingAddressIdOfDao(Student stud, Address address) {
		Session s = sf.openSession();
		s.delete(address);
		s.update(stud);
		s.beginTransaction().commit();
		System.out.println("Address Details Deleted Successfully");

	}

	@Override
	public void addExistingStudentToAddressOfDao(Student stud) {
		Session s = sf.openSession();
		Transaction tranx = s.beginTransaction();
		s.saveOrUpdate(stud);
		tranx.commit();
		System.out.println("Address Details Assign Successfully");


	}

	@Override
	public void addExistingAddressTOStudentOfDao(Student stud,Address add) {
		Session s = sf.openSession();
		Transaction tranx = s.beginTransaction();
		s.saveOrUpdate(add);
//		s.saveOrUpdate(stud);
		tranx.commit();
		System.out.println("Student Details Assign Successfully");
	}

}
