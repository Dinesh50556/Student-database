package com.example.studentDatabasee.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.studentDatabasee.Entity.StudentData;

public interface StudentDataRepository extends JpaRepository<StudentData, Long>
{

	
}
