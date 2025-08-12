package com.example.demo.dto;

import java.math.BigDecimal;
import java.util.Date;

public class EmployeeSimpleDTO {

    private int id;
    private String name;
    private Date dob;
    private int sal;
    private String des;
    private String location;
    private String phn;
    private String email;
    private int sysId;
    private String addr;
    private String image;

    public EmployeeSimpleDTO() {}

    public EmployeeSimpleDTO(int id, String name, Date dob, int sal, String des,
                             String location, String phn, String email, int sysId, String addr,String image) {
        this.id = id;
        this.name = name;
        this.dob = dob;
        this.sal = sal;
        this.des = des;
        this.location = location;
        this.phn = phn;
        this.email = email;
        this.sysId = sysId;
        this.addr = addr;
        this.image = image;
    }



	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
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

	public int getSal() {
		return sal;
	}

	public void setSal(int sal) {
		this.sal = sal;
	}

	public String getDes() {
		return des;
	}

	public void setDes(String des) {
		this.des = des;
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getSysId() {
		return sysId;
	}

	public void setSysId(int sysId) {
		this.sysId = sysId;
	}

	public String getAddr() {
		return addr;
	}

	public void setAddr(String addr) {
		this.addr = addr;
	}

    // Getters and setters (or use Lombok @Getter @Setter)
    
    
}
