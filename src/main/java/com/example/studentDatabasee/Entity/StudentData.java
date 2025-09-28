package com.example.studentDatabasee.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;


@Getter
@Setter
@ToString
@Entity
public class StudentData 
{
	@Id
	@GeneratedValue
	private Long id;
	private String name;
	private String Address;
	private String Education;
	private Long Phone_num;
	
}
