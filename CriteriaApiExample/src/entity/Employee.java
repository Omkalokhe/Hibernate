package entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "Employee_CriteriaApi")
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int eid;
	private String ename;
	private String eaddress;
	private double salary;

	public int geteId() {
		return eid;
	}

	public void seteId(int eId) {
		this.eid = eId;
	}

	public String geteName() {
		return ename;
	}

	public void seteName(String eName) {
		this.ename = eName;
	}

	public String geteAddress() {
		return eaddress;
	}

	public void seteAddress(String eAddress) {
		this.eaddress = eAddress;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [eId=" + eid + ", eName=" + ename + ", eAddress=" + eaddress + ", salary=" + salary + "]";
	}

}
