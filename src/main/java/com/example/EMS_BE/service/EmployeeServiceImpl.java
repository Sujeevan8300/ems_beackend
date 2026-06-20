package com.example.EMS_BE.service;

import com.example.EMS_BE.document.Employee;
import com.example.EMS_BE.repository.EmployeeRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService {
  @Autowired
  private EmployeeRepository employeeRepository;

  @Override
  public Employee addEmployee(Employee employee) {
    Employee resp = employeeRepository.save(employee);
    return resp;
  }

  @Override
  public List<Employee> findAllEmployees() {
    List<Employee> employees = employeeRepository.findAll();
    return employees;
  }

  @Override
  public Employee findEmployeeById(Long id) {
    Employee employee = employeeRepository.findById(id).orElseThrow(()->new RuntimeException("Employee not found") );
    return employee;
  }

  @Override
  public Employee updateEmployeeById(Long id, Employee employee) {
    Employee exiting = employeeRepository.findById(id).orElseThrow(()->new RuntimeException("Employee not found") );
    exiting.setName(employee.getName());
    exiting.setDesignation(employee.getDesignation());
    exiting.setSalary(employee.getSalary());
    Employee updatedEmployee = employeeRepository.save(exiting);
    return updatedEmployee;
  }

  @Override
  public void deleteEmployeeById(Long  id) {
    employeeRepository.deleteById(id);
  }
}
