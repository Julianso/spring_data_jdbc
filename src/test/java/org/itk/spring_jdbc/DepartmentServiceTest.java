package org.itk.spring_jdbc;

import org.itk.spring_jdbc.entity.Department;
import org.itk.spring_jdbc.repository.DepartmentRepository;
import org.itk.spring_jdbc.repository.EmployeeRepository;
import org.itk.spring_jdbc.service.DepartmentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;


@ExtendWith(SpringExtension.class)
@SpringBootTest
public class DepartmentServiceTest {

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @BeforeEach
    public void setup() {
        employeeRepository.deleteAll();
        departmentRepository.deleteAll();
    }

    @Test
    public void testGetAllDepartmentsOK() {
        Department department1 = Department.builder().name("radiotherapy department").build();
        departmentRepository.save(department1);

        Department department2 = Department.builder().name("abdominal department").build();
        departmentRepository.save(department2);

        List<Department> departments = departmentService.findAll();

        assertNotNull(departments);
        assertEquals(2, departments.size());
    }

    @Test
    public void testFindDepartmentByIdOK() {
        Department department = Department.builder().name("radiotherapy department").build();
        Department savedDepartment = departmentRepository.save(department);

        Department foundDepartment = departmentService.findById(savedDepartment.getId());

        assertNotNull(foundDepartment);
        assertEquals(savedDepartment.getName(), foundDepartment.getName());
    }

    @Test
    public void testCreateDepartmentOK() {
        Department department = Department.builder().name("chemotherapy department").build();
        Department createdDepartment = departmentService.create(department);

        assertNotNull(createdDepartment);
        assertEquals(department.getName(), createdDepartment.getName());
    }

    @Test
    public void testUpdateDepartmentOK() {
        Department department = Department.builder().name("chemotherapy department").build();
        Department savedDepartment = departmentRepository.save(department);

        Department updatedDepartment = Department.builder().name("radiotherapy department").build();
        Department updatedSavedDepartment = departmentService.update(savedDepartment.getId(), updatedDepartment);

        assertNotNull(updatedSavedDepartment);
        assertEquals(updatedDepartment.getName(), updatedSavedDepartment.getName());
    }

    @Test
    public void testDeleteDepartmentOK() {
        Department department = Department.builder().name("radiotherapy department").build();
        Department savedDepartment = departmentRepository.save(department);

        departmentService.delete(savedDepartment.getId());

        Optional<Department> optionalDepartment = departmentRepository.findById(savedDepartment.getId());
        assertFalse(optionalDepartment.isPresent());
    }
}