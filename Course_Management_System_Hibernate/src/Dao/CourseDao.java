package Dao;

import java.util.List;

import Entity.Batch;
import Entity.Course;
import Entity.Faculty;
import Entity.Student;

public interface CourseDao {
	public void addCourseDao(Course c);

	public List<Course> displayCourseDao();

	public void addFacultyDao(Faculty f);

	public List<Faculty> displayFacultyDao();

	public void addBatchDao(Batch b);

	public List<Batch> displayBatchDao();

	public void addStudentDao(Student s);

	public List<Student> displayStudentDao();

	public Course getCourseUsingId(int id);

	public Faculty getFacultyUsingId(int id);

	public Batch getBatchUsingId(int id);
}
