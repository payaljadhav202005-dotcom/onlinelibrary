package com.onlinelibrary.OnlinelibraryProject.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
public class Feedback {
	@Id
	@NotBlank(message="name cannot be blank")
	@Pattern(regexp="^[a=zA-Z\s]+$",message="name can contain only alphabets")
	private String name;
	@NotBlank(message="emailid cannot be blank")
	@Email(message="invalid email id")
	private String emailid;
	@NotBlank(message="describe your feedback")
	@Pattern(regexp="^[a=zA-Z\s]+$",message="name can contain only alphabets")
	private String feedback;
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
	public String getFeedback() {
		return feedback;
	}
	public void setFeedback(String feedback) {
		this.feedback = feedback;
	}
	

}
