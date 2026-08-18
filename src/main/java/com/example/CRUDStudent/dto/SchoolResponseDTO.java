package com.example.CRUDStudent.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SchoolResponseDTO {

    private Long id;
    private String schoolName;
    private String email;
    private String address;
    private String city;
    private String contactNumber;
    private Integer establishedYear;
}
