package com.iqquestlearning.be.models;
	import lombok.Data;
	import lombok.Builder;
	@Data
	@Builder
	public class AdminRequestDTO {
	    private String email;
	    private String password;
	    private String firstName;
	    private Long phno;
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}
	}


