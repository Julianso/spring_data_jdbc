package org.itk.spring_jdbc.service;

import lombok.AllArgsConstructor;
import org.itk.spring_jdbc.entity.Department;
import org.itk.spring_jdbc.exception.departments.DepartmentNotFoundException;
import org.itk.spring_jdbc.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public Department findById(Long id) {
        return departmentRepository.findById(id).orElseThrow(DepartmentNotFoundException::new);
    }

    public List<Department> findAll() {
        return departmentRepository.findAll();
    }

    public Department create(Department department) {
        return departmentRepository.save(department);
    }

    public Department update(Long id, Department departmentDetails) {
        Department department = departmentRepository.findById(id).orElseThrow((DepartmentNotFoundException::new));

        department.setName(departmentDetails.getName());

        return departmentRepository.save(department);
    }

    public void delete(Long id) {
        departmentRepository.delete(departmentRepository.findById(id).orElseThrow((DepartmentNotFoundException::new)));
    }
}
