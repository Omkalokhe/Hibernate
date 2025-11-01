package entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Company {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int cmpId;
	private String cmpName;
	private String cmpAdddress;
	private String cmpType;
	private int cmpPincode;

	public int getCmpId() {
		return cmpId;
	}

	public void setCmpId(int cmpId) {
		this.cmpId = cmpId;
	}

	public String getCmpName() {
		return cmpName;
	}

	public void setCmpName(String cmpName) {
		this.cmpName = cmpName;
	}

	public String getCmpAdddress() {
		return cmpAdddress;
	}

	public void setCmpAdddress(String cmpAdddress) {
		this.cmpAdddress = cmpAdddress;
	}

	public String getCmpType() {
		return cmpType;
	}

	public void setCmpType(String cmpType) {
		this.cmpType = cmpType;
	}

	public int getCmpPincode() {
		return cmpPincode;
	}

	public void setCmpPincode(int cmpPincode) {
		this.cmpPincode = cmpPincode;
	}

	@Override
	public String toString() {
		return "Company [cmpId=" + cmpId + ", cmpName=" + cmpName + ", cmpAdddress=" + cmpAdddress + ", cmpType="
				+ cmpType + ", cmpPincode=" + cmpPincode + "]";
	}

}
