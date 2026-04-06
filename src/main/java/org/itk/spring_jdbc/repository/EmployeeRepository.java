package org.itk.spring_jdbc.repository;

import org.itk.spring_jdbc.entity.Employee;
import org.itk.spring_jdbc.projection.EmployeeProjection;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<EmployeeProjection> findAllBy();
}
