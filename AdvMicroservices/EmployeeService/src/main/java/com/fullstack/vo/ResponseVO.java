package com.fullstack.vo;

import com.fullstack.entity.Employee;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class ResponseVO {

    private Department department;

    private Employee employee;

}
