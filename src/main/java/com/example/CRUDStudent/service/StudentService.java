package com.example.CRUDStudent.service;

import com.example.CRUDStudent.dto.StudentRequestDTO;
import com.example.CRUDStudent.dto.StudentResponseDTO;
import com.example.CRUDStudent.exceptions.StudentNotFoundException;
import com.example.CRUDStudent.model.School;
import com.example.CRUDStudent.model.Student;
import com.example.CRUDStudent.repository.SchoolRepository;
import com.example.CRUDStudent.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {


    @Autowired
    private StudentRepository studentRepo;

    @Autowired
    private SchoolRepository schoolRepo;


    public StudentResponseDTO createStudent(StudentRequestDTO studentRequestDTO) {
        School school = schoolRepo.findById(studentRequestDTO.getSchoolId())
                .orElseThrow(() -> new StudentNotFoundException("School not found with id: " + studentRequestDTO.getSchoolId()));

        Student student = new Student();
        student.setFirstName(studentRequestDTO.getFirstName());
        student.setLastName(studentRequestDTO.getLastName());
        student.setEmail(studentRequestDTO.getEmail());
        student.setGender(studentRequestDTO.getGender());
        student.setDateOfBirth(studentRequestDTO.getDateOfBirth());
        student.setGrade(studentRequestDTO.getGrade());
        student.setRollNumber(studentRequestDTO.getRollNumber());
        student.setSchool(school);

        Student savedStudent = studentRepo.save(student);

        StudentResponseDTO studentResponseDTO = new StudentResponseDTO();
        studentResponseDTO.setId(savedStudent.getId());
        studentResponseDTO.setFirstName(savedStudent.getFirstName());
        studentResponseDTO.setLastName(savedStudent.getLastName());
        studentResponseDTO.setEmail(savedStudent.getEmail());
        studentResponseDTO.setGender(savedStudent.getGender());
        studentResponseDTO.setDateOfBirth(savedStudent.getDateOfBirth());
        studentResponseDTO.setGrade(savedStudent.getGrade());
        studentResponseDTO.setRollNumber(savedStudent.getRollNumber());
        studentResponseDTO.setSchoolId(savedStudent.getSchool().getId());
        studentResponseDTO.setSchoolName(savedStudent.getSchool().getSchoolName());

        return studentResponseDTO;
    }


    public List<Student> getAllStudents(){
        return studentRepo.findAll();
    }

    public Student getStudentById(Long id){
        return studentRepo.findById(id).orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));
    }

    public StudentResponseDTO updateStudentById(Long id, StudentRequestDTO studentRequestDTO) {

        Student student = studentRepo.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));

        student.setFirstName(studentRequestDTO.getFirstName());
        student.setLastName(studentRequestDTO.getLastName());
        student.setEmail(studentRequestDTO.getEmail());
        student.setGender(studentRequestDTO.getGender());
        student.setDateOfBirth(studentRequestDTO.getDateOfBirth());
        student.setGrade(studentRequestDTO.getGrade());
        student.setRollNumber(studentRequestDTO.getRollNumber());

        studentRepo.save(student);

        StudentResponseDTO studentResponseDTO = new StudentResponseDTO();

        studentResponseDTO.setId(student.getId());
        studentResponseDTO.setFirstName(student.getFirstName());
        studentResponseDTO.setLastName(student.getLastName());
        studentResponseDTO.setEmail(student.getEmail());
        studentResponseDTO.setGender(student.getGender());
        studentResponseDTO.setDateOfBirth(student.getDateOfBirth());
        studentResponseDTO.setGrade(student.getGrade());
        studentResponseDTO.setRollNumber(student.getRollNumber());

        return studentResponseDTO;

    }

    public String deleteStudentById(Long id){
        studentRepo.findById(id).orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));
        studentRepo.deleteById(id);
        return "Student with id " + id + " has been deleted";
    }


    public List<Student> findByFirstName(String firstName){
        return studentRepo.findByFirstName(firstName);
    }

    public Student findByRollNumber(Long rollNumber){
        return studentRepo.findByRollNumber(rollNumber)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with roll number: " + rollNumber));
    }


}
