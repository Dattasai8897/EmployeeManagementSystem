package com.example.demo.dto;

public class EmpDetailsToFill {
	
	private String name;
	private String des;
	private int sal;
	private String email;
	
	
	
	
	
	public EmpDetailsToFill() {
		super();
	}
	public EmpDetailsToFill(String name, String des, int sal, String email) {
		super();
		this.name = name;
		this.des = des;
		this.sal = sal;
		this.email = email;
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
