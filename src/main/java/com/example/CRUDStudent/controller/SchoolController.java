package com.example.CRUDStudent.controller;


import com.example.CRUDStudent.dto.SchoolRequestDTO;
import com.example.CRUDStudent.dto.SchoolResponseDTO;
import com.example.CRUDStudent.model.School;
import com.example.CRUDStudent.service.SchoolService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/school")
@AllArgsConstructor
@NoArgsConstructor
public class SchoolController {


    @Autowired
    private SchoolService schoolService;


    @PostMapping("/createSchool")
    public ResponseEntity<SchoolResponseDTO> createSchool(@Valid @RequestBody SchoolRequestDTO schoolRequestDTO) {
        SchoolResponseDTO savedSchool = schoolService.createSchool(schoolRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedSchool);
    }

    @GetMapping("/getALlSchools")
    public ResponseEntity<List<SchoolResponseDTO>> getAllSchool() {
        List<SchoolResponseDTO> schools = schoolService.getAllSchool();
        return ResponseEntity.status(HttpStatus.OK).body(schools);
    }

    @GetMapping("/getSchoolBy-id/{id}")
    public ResponseEntity<School> getSchoolById(Long id){
        schoolService.findById(id);
        return ResponseEntity.status(HttpStatus.OK).body(schoolService.findById(id));
    }


    @PutMapping("/updateSchool/{id}")
    public ResponseEntity<SchoolResponseDTO> updateSchoolById(@Valid @RequestBody Long id, SchoolRequestDTO schoolRequestDTO) {
        SchoolResponseDTO updatedSchool = schoolService.updateSchoolById(id, schoolRequestDTO);
        return ResponseEntity.status(HttpStatus.OK).body(updatedSchool);
    }

    @DeleteMapping("/deleteSchool/{id}")
    public ResponseEntity<String> deleteSchoolById(Long id) {
        schoolService.deleteSchoolById(id);
        return ResponseEntity.status(HttpStatus.OK).body("School deleted successfully");

    }

}
