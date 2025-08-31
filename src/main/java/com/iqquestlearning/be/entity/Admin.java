package com.iqquestlearning.be.entity;
import java.util.UUID;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
@Entity
@Getter
@Data
@Table(name="admin")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Admin {
	@Id
    @GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	private String firstName;
	private String lastName;
	private String email;
	private String password;
	private Long phno;
	public Object getName() {
		// TODO Auto-generated method stub
		return firstName;
	}
	public Object getEmail() {
		// TODO Auto-generated method stub
		return email;
	}
	public Object getPhone() {
		// TODO Auto-generated method stub
		return phno;
	}
}

