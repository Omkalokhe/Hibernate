package service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import config.HibernateConfig;
import entity.Student;
import entity.Subject;

public class StudentServiceImpl implements StudentService {
	SessionFactory sf = HibernateConfig.getSessionFactory();
	Scanner sc = new Scanner(System.in);

	@Override
	public void addStudent() {
		Session s = sf.openSession();
		System.out.println("Enter Number of student u need to Add");
		int n = sc.nextInt();
		for (int i = 1; i <= n; i++) {
			Student stud = new Student();
			System.out.println("Enter Student Name");
			stud.setsName(sc.next());
			System.out.println("Enter Number of subject u need to add");
			int sCount = sc.nextInt();
			List<Subject> subList = new ArrayList<Subject>();
			for (int j = 1; j <= sCount; j++) {
				Subject sub = new Subject();
				System.out.println("Enter Subject Name");
				sub.setSubName(sc.next());
				sub.setStudent(stud);
				subList.add(sub);
			}
			stud.setSubject(subList);
			s.save(stud);
		}
		s.beginTransaction().commit();
		System.out.println("Student Added Successfully");

	}

	@Override
	public void getStudentOnlyUsingsid() {
		Session s = sf.openSession();
		System.out.println("Enter Student Id u need to Display the Details");
		int id = sc.nextInt();
		Student stud = s.get(Student.class, id);
		if (stud != null) {
			System.out.println("Student Name" + stud.getsName());
//			System.out.println("Student Subjects : "+stud.getSubject());
		} else {
			System.out.println("Invalid Student ID");
		}

	}

	@Override
	public void getSubjectOnlyUsingsid() {
		Session s = sf.openSession();
		System.out.println("Enter Student Id u need to Display the Details");
		int id = sc.nextInt();
		Student stud = s.get(Student.class, id);
		if (stud != null) {
			List<Subject> subList = stud.getSubject();
			System.out.println("Subjects of Student whose id is " + id + " :");
			for (Subject subject : subList) {
				System.out.println(subject);
			}
		} else {
			System.out.println("Invalid Student ID");
		}

	}

	@Override
	public void updateStudentDetailsUsingsid() {
		Session s = sf.openSession();
		System.out.println("Enter Student Id u need to Display the Details");
		int id = sc.nextInt();
		Student stud = s.get(Student.class, id);
		if (stud != null) {
			System.out.println("Enter Name u Need to update");
			stud.setsName(sc.next());
			s.update(stud);
			s.beginTransaction().commit();
		} else {
			System.out.println("Invalid Student ID");
		}

	}

	@Override
	public void updateSubjectDetailsUsingsid() {
		Session s = sf.openSession();
		System.out.println("Enter Student Id u need to Display the Details");
		int id = sc.nextInt();
		Student stud = s.get(Student.class, id);
		if (stud != null) {
			List<Subject> subList = stud.getSubject();
			for (Subject subject : subList) {
				System.out.println("Enter Subject Id you Need to update");
				if (subject.getSubId() == sc.nextInt()) {
					System.out.println("Enter Subject Name u need to update");
					subject.setSubName(sc.next());
					s.update(stud);
					s.beginTransaction().commit();
					break;
				}
			}
		} else {
			System.out.println("Invalid Student ID");
		}

	}

	@Override
	public void deleteStudentOnlyUsingsid() {

		Session s = sf.openSession();
		System.out.println("Enter Student Id u need to Display the Details");
		int id = sc.nextInt();
		Student stud = s.get(Student.class, id);
		if (stud != null) {
			List<Subject> subList = stud.getSubject();
			for (Subject subject : subList) {
				subject.setStudent(null);
			}
			stud.setSubject(null);

			s.update(stud);
			s.delete(stud);
			s.delete(stud);
			s.beginTransaction().commit();
		} else {
			System.out.println("Invalid Student ID");
		}

	}

	@Override
	public void deleteSubjectOnlyUsingsid() {

		Session s = sf.openSession();
		System.out.println("Enter Student Id u need to Delete the Subject");
		int id = sc.nextInt();
		Student stud = s.get(Student.class, id);
		Subject sub = null;
		if (stud != null) {
			List<Subject> ls = stud.getSubject();
			System.out.println("Enter the SUbject ID ::");
			int sid = sc.nextInt();
			for (Subject subject : ls) {
				if (subject != null && subject.getSubId() == sid) {
					sub = subject;
					break;
				}
			}

			sub.setStudent(null);
			ls.remove(sub);
			stud.setSubject(ls);
			s.delete(sub);

			s.beginTransaction().commit();
			System.out.println("Subject deledted");
		} else {
			System.out.println("Invalid Student ID");
		}

	}

	@Override
	public void assignStudenttoExitingSunject() {
		Session s = sf.openSession();
		Student stud = new Student();
		System.out.println("Enter the id of subject u need to assing the student");
		int id = sc.nextInt();
		Subject subject = s.get(Subject.class, id);
		if (subject != null) {
			boolean flag = true;
			while (flag) {
				System.out.println("1.Add New Student");
				System.out.println("2.Assign to existing student");
				System.out.println("3.Exit");
				int choice = sc.nextInt();
				switch (choice) {
				case 1:
					System.out.println("Enter the Student Name");
					stud.setsName(sc.next());
					List<Subject> subList = new ArrayList<>();
					subList.add(subject);
					subject.setStudent(stud);
					stud.setSubject(subList);
					s.save(stud);
					s.update(subject);
					s.beginTransaction().commit();
					break;
				case 2:
					System.out.println("Enter the student id u need to assign subject");
					int sid = sc.nextInt();
					Student student = s.get(Student.class, sid);
					if (student != null) {
						List<Subject> subList1 = student.getSubject();

						if (subList1 == null) {
						subList = new ArrayList<>();
						}
						subList1.add(subject);
						student.setSubject(subList1);
						subject.setStudent(student);

						s.beginTransaction();
						s.update(student);
						s.update(subject);
						s.getTransaction().commit();

						System.out.println("Subject assigned to existing student successfully.");
					} else {
						System.out.println("Invalid Student ID");
					}
					break;
				case 3:
					flag = false;
					break;
				default:
					System.out.println("Invalid Choice Please Enter valid choice....!!!");
					break;
				}

			}
		}

	}
}
