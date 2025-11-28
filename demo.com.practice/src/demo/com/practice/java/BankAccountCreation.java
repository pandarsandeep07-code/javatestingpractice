package demo.com.practice.java;

public class BankAccountCreation {

	int custid;
	String name;
	String address;

	public BankAccountCreation(int custid, String name, String address) {

		this.custid = custid;
		this.name = name;
		this.address = address;
	}

	public int getCustid() {
		return custid;
	}

	public void setCustid(int custid) {
		this.custid = custid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "BankAccountCreation [custid=" + custid + ", name=" + name + ", address=" + address + "]";
	}

	
	
}
