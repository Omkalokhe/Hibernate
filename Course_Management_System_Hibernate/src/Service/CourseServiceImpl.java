package Service;

import java.util.List;
import java.util.Scanner;

import Dao.CourseDao;
import Dao.CourseDaoImpl;
import Entity.Batch;
import Entity.Course;
import Entity.Faculty;
import Entity.Student;

public class CourseServiceImpl implements CourseService {
	Scanner sc = new Scanner(System.in);
	CourseDao cd = new CourseDaoImpl();

	@Override
	public void addCourse() {
		System.out.println("Enter Number of courses u need to add");
		int n = sc.nextInt();
		for (int i = 1; i <= n; i++) {
			Course c = new Course();
			System.out.println("Enter Course Name");
			c.setcName(sc.next());
			cd.addCourseDao(c);
		}

	}

	@Override
	public void displayCourse() {
		List<Course> Courses = cd.displayCourseDao();
		for (Course course : Courses) {
			System.out.println("Course Id : " + course.getcId());
			System.out.println("Course Name : " + course.getcName());
		}

	}

	@Override
	public void addFaculty() {
		System.out.println("Enter Number of Faculty u need to add");
		int n = sc.nextInt();
		for (int i = 1; i <= n; i++) {
			Faculty f = new Faculty();
			System.out.println("Enter Faculty Name");
			f.setfName(sc.next());
			System.out.println("Enter Course Id u need to assign to the faculty");
			Course course = cd.getCourseUsingId(sc.nextInt());
			if(course!=null) {
			f.setCourse(course);
			cd.addFacultyDao(f);
		}else {
			System.out.println("Course id is Invalid");
		}
		}

	}

	@Override
	public void displayFaculty() {
		List<Faculty> faculties = cd.displayFacultyDao();
		for (Faculty faculty : faculties) {
			System.out.println("Faculty Id : " + faculty.getfId());
			System.out.println("Faculty Name : " + faculty.getfName());
		}
	}

	@Override
	public void addBatch() {
		System.out.println("Enter Number of Batch u need to add");
		int n = sc.nextInt();
		for (int i = 1; i <= n; i++) {
			Batch b = new Batch();
			System.out.println("Enter Batch Name");
			b.setbName(sc.next());
			System.out.println("Enter Faculty Id u need to assign to the Batch");
			Faculty faculty = cd.getFacultyUsingId(sc.nextInt());
			if(faculty!=null) {
				b.setFaculty(faculty);
				cd.addBatchDao(b);
			}else {
				System.out.println("Faculty id is Invalid");
			}
		}
	}

	@Override
	public void displayBatch() {
		List<Batch> batches = cd.displayBatchDao();
		for (Batch batch : batches) {
			System.out.println("Batch Id : " + batch.getbId());
			System.out.println("Batch Name : " + batch.getbName());
		}
	}

	@Override
	public void addStudent() {
		System.out.println("Enter Number of Batch u need to add");
		int n = sc.nextInt();
		for (int i = 1; i <= n; i++) {
			Student stud = new Student();
			System.out.println("Enter Student Name");
			stud.setsName(sc.next());
			System.out.println("Enter Batch Id u need to assign to the Student");
			Batch batch = cd.getBatchUsingId(sc.nextInt());
			if(batch!=null) {
				stud.setBatch(batch);
				cd.addStudentDao(stud);
			}else {
				System.out.println("Batch id is Invalid");
			}
		}
	}

	@Override
	public void displayStudent() {
		List<Student> students = cd.displayStudentDao();
		for (Student student : students) {
			System.out.println("Student Id : " + student.getsId());
			System.out.println("Student Name : " + student.getsName());
		}
	}

}
