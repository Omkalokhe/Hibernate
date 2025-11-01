package entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;



@Entity
@NamedQueries({ 
	@NamedQuery(name = "getAllEmployee", query = "from Employee"),
	@NamedQuery(name = "getMaxSalary", query = "select max(salary) from Employee"),
	@NamedQuery(name = "updateNameByEid", query = "update Employee set ename =:name where eid =:id") })

@NamedNativeQueries({
	@NamedNativeQuery(name = "getEmployee",query = "select * from Employee_NamedQuery" ,resultClass = Employee.class),
	@NamedNativeQuery(name="getMaxSalaryNative",query = "select max(salary) from Employee_NamedQuery",resultClass = Employee.class),
	@NamedNativeQuery(name="updateNameByEidNative",query="update Employee_NamedQuery set ename=? where eid=?")
})
@Table(name = "Employee_NamedQuery")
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
