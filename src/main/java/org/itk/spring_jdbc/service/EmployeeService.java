package org.itk.spring_jdbc.service;

import org.itk.spring_jdbc.entity.Employee;
import org.itk.spring_jdbc.exception.departments.EmployeeNotFoundException;
import org.itk.spring_jdbc.projection.EmployeeProjection;
import org.itk.spring_jdbc.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<EmployeeProjection> findAll() {
        return employeeRepository.findAllBy();
    }

    public Employee findById(Long id) {
        return employeeRepository.findById(id).orElseThrow((EmployeeNotFoundException::new));
    }

    public Employee create(Employee employee) {
        return employeeRepository.save(employee);
    }

    public Employee update(Long id, Employee employeeDetails) {
        Employee employee = employeeRepository.findById(id).orElseThrow((EmployeeNotFoundException::new));

        employee.setFirstName(employeeDetails.getFirstName());
        employee.setLastName(employeeDetails.getLastName());
        employee.setPosition(employeeDetails.getPosition());
        employee.setSalary(employeeDetails.getSalary());
        employee.setDepartment(employeeDetails.getDepartment());

        return employeeRepository.save(employee);
    }

    public void delete(Long id) {
        Employee employee = employeeRepository.findById(id).orElseThrow((EmployeeNotFoundException::new));
        employeeRepository.delete(employee);
    }
}
