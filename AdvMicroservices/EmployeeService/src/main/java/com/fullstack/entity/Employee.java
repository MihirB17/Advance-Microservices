package com.fullstack.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Range;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "EMPLOYEE")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long empId;

    @Size(min = 2,message = "Name cannot be less than 2 letters!")
    private String empName;

    private double empSalary;

    @NotNull(message = "Address cannot be null")
    private String empAddress;

    @Range(min = 1000000000,max = 9999999999L)
    private long empContactNumber;

    private LocalDate empDOB;

    private long deptId;

}
