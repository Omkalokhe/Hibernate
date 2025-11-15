package Dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import Configuration.HibernateConfig;
import Entity.Batch;
import Entity.Course;
import Entity.Faculty;
import Entity.Student;

public class CourseDaoImpl implements CourseDao {
	SessionFactory sf = HibernateConfig.getSessionFactory();

	@Override
	public void addCourseDao(Course c) {
		Session s = sf.openSession();
		s.save(c);
		s.beginTransaction().commit();
		System.out.println("Course Added Successfully");
	}

	@Override
	public List<Course> displayCourseDao() {
		Session s = sf.openSession();
		Query<Course> query = s.createQuery("from Course");
		List<Course> resultList = query.getResultList();
		return resultList;
	}

	@Override
	public void addFacultyDao(Faculty f) {
		Session s = sf.openSession();
		s.save(f);
		s.beginTransaction().commit();
		System.out.println("Faculty Added Successfully");

	}

	@Override
	public List<Faculty> displayFacultyDao() {
		Session s = sf.openSession();
		Query<Faculty> query = s.createQuery("from Faculty");
		List<Faculty> resultList = query.getResultList();
		return resultList;
	}

	@Override
	public void addBatchDao(Batch b) {
		Session s = sf.openSession();
		s.save(b);
		s.beginTransaction().commit();
		System.out.println("Batch Added Successfully");
	}

	@Override
	public List<Batch> displayBatchDao() {
		Session s = sf.openSession();
		Query<Batch> query = s.createQuery("from Batch");
		List<Batch> resultList = query.getResultList();
		return resultList;
	}

	@Override
	public void addStudentDao(Student stud) {
		Session s = sf.openSession();
		s.save(stud);
		s.beginTransaction().commit();
		System.out.println("Student Added Successfully");
	}

	@Override
	public List<Student> displayStudentDao() {
		Session s = sf.openSession();
		Query<Student> query = s.createQuery("from Student");
		List<Student> resultList = query.getResultList();
		return resultList;
	}

	@Override
	public Course getCourseUsingId(int id) {
		Session s = sf.openSession();
		Course course = s.get(Course.class, id);
		return course;

	}

	@Override
	public Faculty getFacultyUsingId(int id) {
		Session s = sf.openSession();
		Faculty faculty = s.get(Faculty.class, id);
		return faculty;
	}

	@Override
	public Batch getBatchUsingId(int id) {
		Session s = sf.openSession();
		Batch batch = s.get(Batch.class, id);
		return batch;
	}

}
