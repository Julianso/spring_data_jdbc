package org.itk.spring_jdbc.repository;

import org.itk.spring_jdbc.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;


public interface DepartmentRepository extends JpaRepository<Department, Long> {}
