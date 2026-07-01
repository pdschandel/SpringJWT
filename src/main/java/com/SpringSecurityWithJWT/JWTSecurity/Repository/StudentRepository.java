package com.SpringSecurityWithJWT.JWTSecurity.Repository;


import com.SpringSecurityWithJWT.JWTSecurity.Models.Student;
import org.springframework.data.jpa.repository.JpaRepository;


public interface StudentRepository extends JpaRepository<Student,Long> {
}
