package com.example.CRUDStudent.controller;


import com.example.CRUDStudent.dto.StudentRequestDTO;
import com.example.CRUDStudent.dto.StudentResponseDTO;
import com.example.CRUDStudent.model.Student;
import com.example.CRUDStudent.service.StudentService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/student")
@AllArgsConstructor
@NoArgsConstructor
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/create")
    public ResponseEntity<StudentResponseDTO> createStudent(@Valid @RequestBody StudentRequestDTO studentRequestDTO){
        StudentResponseDTO savedStudent = studentService.createStudent(studentRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedStudent);
    }


    @GetMapping("/GetAllStudent")
    public ResponseEntity<List<Student>>  getAllStudents(){
        studentService.getAllStudents();
        return ResponseEntity.ok().body(studentService.getAllStudents());
    }

    @GetMapping("getStudentById/{id}")
    public  ResponseEntity<Student> getStudentById(@PathVariable Long id){
         studentService.getStudentById(id);
         return ResponseEntity.ok().body(studentService.getStudentById(id));
    }

    @PutMapping("/updateStudent/{id}")
    public ResponseEntity<StudentResponseDTO> updateStudentById(@PathVariable Long id, @RequestBody StudentRequestDTO studentRequestDTO){
        StudentResponseDTO updatedStudent = studentService.updateStudentById(id, studentRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(updatedStudent);
    }

    @DeleteMapping("/DeleteById/{id}")
    public ResponseEntity<String> deleteStudentById(@PathVariable Long id){
         studentService.deleteStudentById(id);
         return ResponseEntity.ok().body("Student with the" + id + " successfully");
    }

    @GetMapping("/search/name")
    public ResponseEntity<List<Student>> findByFirstName(@RequestParam String firstName){
        List<Student> students = studentService.findByFirstName(firstName);
        return ResponseEntity.ok().body(students);

    }

    @GetMapping("/search/rollNumber")
    public ResponseEntity<Student> findByRollNumber(@RequestParam Long rollNumber){
        Student student = studentService.findByRollNumber(rollNumber);
        return ResponseEntity.ok().body(student);
    }

}
