package org.itk.spring_jdbc;

import org.itk.spring_jdbc.entity.Department;
import org.itk.spring_jdbc.entity.Employee;
import org.itk.spring_jdbc.projection.EmployeeProjection;
import org.itk.spring_jdbc.repository.DepartmentRepository;
import org.itk.spring_jdbc.repository.EmployeeRepository;
import org.itk.spring_jdbc.service.EmployeeService;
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
public class EmployeeServiceTest {

    @Autowired
    private EmployeeService employeeService;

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
    public void testFindAllEmployeesOK() {
        Department department1 = Department.builder().name("radiotherapy department").build();
        departmentRepository.save(department1);

        Employee employee1 = Employee.builder().firstName("Diana").lastName("Stevenson")
                .position("head nurse").salary(100000d).department(department1).build();
        employeeRepository.save(employee1);

        Employee employee2 = Employee.builder().firstName("John").lastName("Johnson")
                .position("manager").salary(50000d).department(department1).build();
        employeeRepository.save(employee2);

        List<EmployeeProjection> employees = employeeService.findAll();

        assertNotNull(employees);
        assertEquals(2, employees.size());
    }

    @Test
    public void testFindEmployeeByIdOK() {
        Department department1 = Department.builder().name("radiotherapy department").build();
        departmentRepository.save(department1);

        Employee employee1 = Employee.builder().firstName("Diana").lastName("Stevenson")
                .position("head nurse").salary(100000d).department(department1).build();
        employeeRepository.save(employee1);

        Employee foundEmployee = employeeService.findById(employee1.getId());

        assertNotNull(foundEmployee);
        assertEquals(employee1.getFirstName(), foundEmployee.getFirstName());
    }

    @Test
    public void testCreateEmployeeOK() {
        Department department1 = Department.builder().name("radiotherapy department").build();
        departmentRepository.save(department1);

        Employee employee1 = Employee.builder().firstName("Diana").lastName("Stevenson")
                .position("head nurse").salary(100000d).department(department1).build();
        Employee createdEmployee = employeeService.create(employee1);

        assertNotNull(createdEmployee);
        assertEquals(employee1.getFirstName(), createdEmployee.getFirstName());
    }

    @Test
    public void testUpdateEmployeeOK() {
        Department department1 = Department.builder().name("radiotherapy department").build();
        departmentRepository.save(department1);

        Employee employee1 = Employee.builder().firstName("Diana").lastName("Stevenson")
                .position("head nurse").salary(100000d).department(department1).build();
        Employee createdEmployee = employeeService.create(employee1);

        Employee updatedEmployee = Employee.builder().firstName("Helen").lastName("Honor")
                .position("head of hospital").salary(100000d).build();
        Employee updatedSavedEmployee = employeeService.update(createdEmployee.getId(), updatedEmployee);

        assertNotNull(updatedSavedEmployee);
        assertEquals(updatedEmployee.getFirstName(), updatedSavedEmployee.getFirstName());
    }

    @Test
    public void testDeleteEmployeeOK() {
        Department department1 = Department.builder().name("radiotherapy department").build();
        departmentRepository.save(department1);

        Employee employee1 = Employee.builder().firstName("Diana").lastName("Stevenson")
                .position("head nurse").salary(100000d).department(department1).build();
        Employee createdEmployee = employeeService.create(employee1);

        employeeService.delete(createdEmployee.getId());

        Optional<Employee> optionalEmployees = employeeRepository.findById(createdEmployee.getId());
        assertFalse(optionalEmployees.isPresent());
    }
}