package com.example.CRUDStudent.service;

import com.example.CRUDStudent.dto.SchoolRequestDTO;
import com.example.CRUDStudent.dto.SchoolResponseDTO;
import com.example.CRUDStudent.exceptions.StudentNotFoundException;
import com.example.CRUDStudent.model.School;
import com.example.CRUDStudent.repository.SchoolRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@NoArgsConstructor
public class SchoolService {

    @Autowired
    private SchoolRepository schoolRepository;

    public SchoolResponseDTO createSchool(SchoolRequestDTO schoolRequestDTO){

        School school = new School();

        school.setSchoolName(schoolRequestDTO.getSchoolName());
        school.setEmail(schoolRequestDTO.getEmail());
        school.setAddress(schoolRequestDTO.getAddress());
        school.setCity(schoolRequestDTO.getCity());
        school.setContactNumber(schoolRequestDTO.getContactNumber());
        school.setEstablishedYear(schoolRequestDTO.getEstablishedYear());

        School savedSchool = schoolRepository.save(school);

        SchoolResponseDTO schoolResponseDTO = new SchoolResponseDTO();
        schoolResponseDTO.setId(savedSchool.getId());
        schoolResponseDTO.setSchoolName(savedSchool.getSchoolName());
        schoolResponseDTO.setEmail(savedSchool.getEmail());
        schoolResponseDTO.setAddress(savedSchool.getAddress());
        schoolResponseDTO.setCity(savedSchool.getCity());
        schoolResponseDTO.setContactNumber(savedSchool.getContactNumber());
        schoolResponseDTO.setEstablishedYear(savedSchool.getEstablishedYear());

        return  schoolResponseDTO;


    }


    public List<SchoolResponseDTO> getAllSchool(){
        List<School> schools = schoolRepository.findAll();
        return schools.stream()
                .map(school -> new SchoolResponseDTO(
                        school.getId(),
                        school.getSchoolName(),
                        school.getEmail(),
                        school.getAddress(),
                        school.getCity(),
                        school.getContactNumber(),
                        school.getEstablishedYear()
                ))
                .collect(Collectors.toList());
    }


    public School findById(Long id){
        return schoolRepository.findById(id).orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));

    }

    public SchoolResponseDTO updateSchoolById(Long id, SchoolRequestDTO schoolRequestDTO){

        School school = schoolRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));


        school.setSchoolName(schoolRequestDTO.getSchoolName());
        school.setEmail(schoolRequestDTO.getEmail());
        school.setAddress(schoolRequestDTO.getAddress());
        school.setCity(schoolRequestDTO.getCity());
        school.setContactNumber(schoolRequestDTO.getContactNumber());
        school.setEstablishedYear(schoolRequestDTO.getEstablishedYear());

        School updatedSchool = schoolRepository.save(school);

        SchoolResponseDTO schoolResponseDTO = new SchoolResponseDTO();

        schoolResponseDTO.setId(updatedSchool.getId());
        schoolResponseDTO.setSchoolName(updatedSchool.getSchoolName());
        schoolResponseDTO.setEmail(updatedSchool.getEmail());
        schoolResponseDTO.setAddress(updatedSchool.getAddress());
        schoolResponseDTO.setCity(updatedSchool.getCity());
        schoolResponseDTO.setContactNumber(updatedSchool.getContactNumber());

        return schoolResponseDTO;
    }


    public String deleteSchoolById(Long id) {
        if (!schoolRepository.existsById(id)) {
            return "School not found";
        }
        schoolRepository.deleteById(id);
        return "School Deleted Successfully";
    }



}
