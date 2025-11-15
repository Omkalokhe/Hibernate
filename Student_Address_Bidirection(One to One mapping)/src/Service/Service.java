package Service;

public interface Service {
	public void createStudentWithAddress();

	public void createAddressWithStudent();

	public void createStudentOnly();

	public void createAddressOnly();

	public void readAllDetails();

	public void readStudentDetailsUsingStudentId();

	public void readAddresssDetailsUsingStudentId();

	public void readStudentDetailsUsingAddressId();

	public void readAddresssDetailsUsingAddressId();

	public void updateAllDetails();

	public void updateStudentDetailsUsingStudentId();

	public void updateAddresssDetailsUsingStudentId();

	public void updateStudentDetailsUsingAddressId();

	public void updateAddresssDetailsUsingAddressId();

	public void deleteAllDetails();

	public void deleteStudentDetailsUsingStudentId();

	public void deleteAddresssDetailsUsingStudentId();

	public void deleteStudentDetailsUsingAddressId();

	public void deleteAddresssDetailsUsingAddressId();

	public void addExistingStudentToAddress();

	public void addExistingAddressTOStudent();
}
