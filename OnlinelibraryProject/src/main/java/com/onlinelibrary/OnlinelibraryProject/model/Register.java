package com.onlinelibrary.OnlinelibraryProject.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
public class Register {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int regid;
	@NotBlank(message="name cannot be blank")
	@Pattern(regexp = "^[a-zA-Z ]+$", message = "name can contain only alphabets")
	private String name;
	@NotBlank(message="address cannot be blank")
	private String address;
	@NotBlank(message="city cannot be blank")
	private String city;
	@NotBlank(message="gender cannot be blank")
	private String gender;
	@NotBlank(message="mobile cannot be blank")
	@Pattern(regexp="^[6-9][0-9]{9}$",message="invalid mobile no")
	private String mobile;
	@NotBlank(message="emailid cannot be blank")
	@Email(message="invalid email id")
	private String emailid;
	@NotBlank(message="password cannot be blank")
	@Pattern(regexp="^[a-zA-Z0-9!@#$%]{8,15}$",message="enter strong password")
	private String password;
	public int getRegid() {
		return regid;
	}
	public void setRegid(int regid) {
		this.regid = regid;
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
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public String getEmailid() {
		return emailid;
	}
	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	
}
