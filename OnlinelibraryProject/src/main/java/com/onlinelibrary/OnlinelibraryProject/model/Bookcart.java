package com.onlinelibrary.OnlinelibraryProject.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
@Entity
public class Bookcart {
	@Id
	@NotBlank(message="bookname cannot be blank")
	@Pattern(regexp="^[a=zA-Z\s]+$",message="name can contain only alphabets")
	private String bookname;
	@NotBlank(message="emailid cannot be blank")
	@Email(message="invalid email id")
	private String emailid;
	@NotBlank(message="prize cannot be blank")
	private String prize;
	@NotBlank(message="quantity cannot be blank")
	private String quantity;
	@NotBlank(message="amount cannot be blank")
	private String amount;
	public String getBookname() {
		return bookname;
	}
	public void setBookname(String bookname) {
		this.bookname = bookname;
	}
	public String getEmailid() {
		return emailid;
	}
	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}
	public String getPrize() {
		return prize;
	}
	public void setPrize(String prize) {
		this.prize = prize;
	}
	public String getQuantity() {
		return quantity;
	}
	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}
	public String getAmount() {
		return amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}
	
}
