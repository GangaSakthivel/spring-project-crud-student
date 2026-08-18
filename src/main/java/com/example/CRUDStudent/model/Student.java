package com.example.CRUDStudent.model;


import com.example.CRUDStudent.enums.Gender;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "Students")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Student {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; //long wrapper class marks as null but int marks as 0 which is a value

    @NotNull
    private String firstName;

    private String lastName;

    @Email
    @NotNull
    private String email;

    @NotNull
    private Gender gender;

    @NotNull
    private LocalDate dateOfBirth;


    @NotNull
    private String grade;


    @NotNull
    @Column(unique = true)
    private Long rollNumber;


    @ManyToOne
    @JoinColumn(name = "school_id")
    private School school;




}
