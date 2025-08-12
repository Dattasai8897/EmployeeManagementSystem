package com.example.demo.dto;

import java.util.Date;

public class ExcelFile {

	private int sNo;
	private String empName;
	private Date dateOfJoining;
	private double salary;
	private int empNumber;
	
	
	
	
	public ExcelFile(String empName, Date dateOfJoining, double salary, int empNumber) {
		super();
		this.empName = empName;
		this.dateOfJoining = dateOfJoining;
		this.salary = salary;
		this.empNumber = empNumber;
	}
	public ExcelFile(int sNo, String empName, Date dateOfJoining, double salary, int empNumber) {
		super();
		this.sNo = sNo;
		this.empName = empName;
		this.dateOfJoining = dateOfJoining;
		this.salary = salary;
		this.empNumber = empNumber;
	}
	public int getsNo() {
		return sNo;
	}
	public void setsNo(int sNo) {
		this.sNo = sNo;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public Date getDateOfJoining() {
		return dateOfJoining;
	}
	public void setDateOfJoining(Date dateOfJoining) {
		this.dateOfJoining = dateOfJoining;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public int getEmpNumber() {
		return empNumber;
	}
	public void setEmpNumber(int empNumber) {
		this.empNumber = empNumber;
	}
	
	
}
