package com.pppspring.demo.entity;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@DynamicInsert
//@DynamicUpdate
@Entity
public class User extends BaseEntity{
	
	@Id @GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
    private String firstname;
    private String lastname;
    
    @Column(unique = true) // null 값을 가질수 있지만, 단 하나
    @NotEmpty(message = "Email cannot be empty") // null 값이랑 Empty는 다름
    											 // Empty가 되서는 안된다
    @Email(message = "Invalid email format") //이메일 형식을 체크 hello@goggle.com
    private String email;
    
    public User(String firstname, String lastname, String email) {
    	this.firstname = firstname;
    	this.lastname = lastname;
    	this.email = email;    	
    }

}
