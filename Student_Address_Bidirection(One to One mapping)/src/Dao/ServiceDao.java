package Dao;

import java.util.List;

import Entity.Address;
import Entity.Student;

public interface ServiceDao {
	public void createStudentWithAddressOfDao(Student stud,Address add);

	public void createAddressWithStudentOfDao(Student stud,Address add);

	public void createStudentOnlyOfDao(Student stud);

	public void createAddressOnlyOfDao(Address add);

	public List readAllDetailsOfDao();

	public Student readStudentDetailsUsingStudentIdOfDao(int id);

	public Student readAddresssDetailsUsingStudentIdOfDao(int id);

	public Address readStudentDetailsUsingAddressIdOfDao(int id);

	public Address readAddresssDetailsUsingAddressIdOfDao(int id);

	public void updateAllDetailsOfDao(Student stud);

	public void updateStudentDetailsUsingStudentIdOfDao(Student stud);

	public void updateAddresssDetailsUsingStudentIdOfDao(Student stud);

	public void updateStudentDetailsUsingAddressIdOfDao(Address address);

	public void updateAddresssDetailsUsingAddressIdOfDao(Address address);

	public void deleteAllDetailsOfDao(Student stud);

	public void deleteStudentDetailsUsingStudentIdOfDao(Student stud,Address address);

	public void deleteAddresssDetailsUsingStudentIdOfDao(Student stud, Address address);

	public void deleteStudentDetailsUsingAddressIdOfDao(Student stud, Address address);

	public void deleteAddresssDetailsUsingAddressIdOfDao(Student stud, Address address);

	public void addExistingStudentToAddressOfDao(Student stud);

	public void addExistingAddressTOStudentOfDao(Student stud,Address add);
}
