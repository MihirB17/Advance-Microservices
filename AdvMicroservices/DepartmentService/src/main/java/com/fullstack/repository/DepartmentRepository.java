package com.fullstack.repository;

import com.fullstack.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department,Long> {

    //Custom Methods

}
