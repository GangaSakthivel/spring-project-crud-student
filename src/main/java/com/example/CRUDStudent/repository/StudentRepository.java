package com.example.CRUDStudent.repository;

import com.example.CRUDStudent.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByFirstName(String firstName);
    Optional<Student> findByRollNumber(Long rollNumber);

}
