package com.example.demo.dto;

import java.util.Date;

import org.antlr.v4.runtime.misc.NotNull;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


public class Employee
{
	
	private int id;
	private String name;
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date dob;
	private String des;
	private int sal;
	private String email;
	private String location;
	private String phn;
	private String addr;
	private int sysid;
	private String delph;
	
	
	






	public Employee(int id, String name, Date dob, String des, int sal, String email, String location, String phn,
			String addr, int sysid, String delph) {
		super();
		this.id = id;
		this.name = name;
		this.dob = dob;
		this.des = des;
		this.sal = sal;
		this.email = email;
		this.location = location;
		this.phn = phn;
		this.addr = addr;
		this.sysid = sysid;
		this.delph = delph;
	}










	public String getDelph() {
		return delph;
	}










	public void setDelph(String delph) {
		this.delph = delph;
	}










	public Employee() {
		
	}
	
	


	public String getEmail() {
		return email;
	}




	public void setEmail(String email) {
		this.email = email;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getPhn() {
		return phn;
	}
	public void setPhn(String phn) {
		this.phn = phn;
	}
	
	public String getAddr() {
		return addr;
	}

	public void setAddr(String addr) {
		this.addr = addr;
	}

	public int getSysid() {
		return sysid;
	}
	public void setSysid(int sysid) {
		this.sysid = sysid;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Date getDob() {
		return dob;
	}
	public void setDob(Date dob) {
		this.dob = dob;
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
	
}
