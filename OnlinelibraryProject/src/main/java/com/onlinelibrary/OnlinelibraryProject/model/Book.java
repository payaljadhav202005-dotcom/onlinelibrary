package com.onlinelibrary.OnlinelibraryProject.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
@Entity
public class Book {
		@Id
		@GeneratedValue(strategy=GenerationType.IDENTITY)
		private int bookid;
		@NotBlank(message="name cannot be blank")
		@Pattern(regexp="^[a=zA-Z\s]+$",message="name can contain only alphabets")
		private String name;
		@NotBlank(message="author name cannot be blank")
		@Pattern(regexp="^[a=zA-Z\s]+$",message="name can contain only alphabets")
		private String authornm;
		@NotBlank(message="prize cannot be blank")
		private String prize;
		@NotBlank(message="language cannot be blank")
		@Pattern(regexp="^[a=zA-Z\s]+$",message="language can contain only alphabets")
		private String language;
		public int getbookid() {
			return bookid;
		}
		public void setbookid(int bookid) {
			this.bookid = bookid;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getAuthornm() {
			return authornm;
		}
		public void setAuthornm(String authornm) {
			this.authornm = authornm;
		}
		public String getPrize() {
			return prize;
		}
		public void setPrize(String prize) {
			this.prize = prize;
		}
		public String getLanguage() {
			return language;
		}
		public void setLanguage(String language) {
			this.language = language;
		}
		
}
