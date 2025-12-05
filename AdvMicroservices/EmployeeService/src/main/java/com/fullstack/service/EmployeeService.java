package com.fullstack.service;

import com.fullstack.entity.Employee;
import com.fullstack.exception.RecordNotFoundException;
import com.fullstack.repository.EmployeeRepostory;
import com.fullstack.vo.Department;
import com.fullstack.vo.ResponseVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmployeeService implements IEmployeeService {

    private final EmployeeRepostory employeeRepostory;

    private final DepartmentClient departmentClient;

    @Override
    public Employee save(Employee employee) {
        return employeeRepostory.save(employee);
    }

    @Override
    public ResponseVO findById(long empId) {

        ResponseVO responseVO = new ResponseVO();

        Employee employee = employeeRepostory.findById(empId).orElseThrow(() -> new RecordNotFoundException("Employee ID Doesnot exist!!"));

        responseVO.setEmployee(employee);

        Department department = departmentClient.findById(employee.getDeptId());

        responseVO.setDepartment(department);

        return responseVO;
    }

    @Override
    public List<Employee> findAll() {
        return employeeRepostory.findAll();
    }

    @Override
    public Employee update(long empId, Employee employee) {

        Employee employee1 = findById(empId).getEmployee();

        employee1.setEmpName(employee.getEmpName());
        employee1.setEmpAddress(employee.getEmpAddress());
        employee1.setEmpDOB(employee.getEmpDOB());
        employee1.setEmpSalary(employee.getEmpSalary());
        employee1.setEmpContactNumber(employee.getEmpContactNumber());


        return employeeRepostory.save(employee1);
    }
}
