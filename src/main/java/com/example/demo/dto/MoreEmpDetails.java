package com.example.demo.dto;



public class MoreEmpDetails {
	
	
	private int id;
	private String empBankName;
	private String empAccNumber;
	private String empIfscCode;
	private String branchLocation;
	private String name;
	private String des;
	private int sal;
	private String email;
	
	
	public MoreEmpDetails() {
		super();
	}
	
	public MoreEmpDetails(int id, String empBankName, String empAccNumber, String empIfscCode, String branchLocation,
			String name, String des, int sal, String email) {
		super();
		this.id = id;
		this.empBankName = empBankName;
		this.empAccNumber = empAccNumber;
		this.empIfscCode = empIfscCode;
		this.branchLocation = branchLocation;
		this.name = name;
		this.des = des;
		this.sal = sal;
		this.email = email;
	}

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getEmpBankName() {
		return empBankName;
	}
	public void setEmpBankName(String empBankName) {
		this.empBankName = empBankName;
	}
	public String getEmpAccNumber() {
		return empAccNumber;
	}
	public void setEmpAccNumber(String empAccNumber) {
		this.empAccNumber = empAccNumber;
	}
	public String getEmpIfscCode() {
		return empIfscCode;
	}
	public void setEmpIfscCode(String empIfscCode) {
		this.empIfscCode = empIfscCode;
	}
	public String getBranchLocation() {
		return branchLocation;
	}
	public void setBranchLocation(String branchLocation) {
		this.branchLocation = branchLocation;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDes() {
		return des;
	}

	public void setDes(String des) {
		this.des = des;
	}

	public int getSal() {
		return sal;
	}

	public void setSal(int sal) {
		this.sal = sal;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	
	
	

}
