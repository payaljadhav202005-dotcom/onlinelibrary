package com.onlinelibrary.OnlinelibraryProject.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
public class Contactus {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int regid;
	@NotBlank(message="name cannot be blank")
	@Pattern(regexp="^[a=zA-Z\s]+$",message="name can contain only alphabets")
	private String name;
	@NotBlank(message="emailid cannot be blank")
	@Email(message="invalid email id")
	private String emailid;
	@NotBlank(message="mobile cannot be blank")
	@Pattern(regexp="^[6-9][0-9]{9}$",message="invalid mobile no")
	private String mobile;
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
	public String getEmailid() {
		return emailid;
	}
	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	
}
