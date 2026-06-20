package com.example.EMS_BE.service;

import com.example.EMS_BE.document.Employee;
import java.util.List;

public interface EmployeeService {
  Employee addEmployee( Employee employee);
  List<Employee> findAllEmployees();
  Employee findEmployeeById(Long id);
  Employee updateEmployeeById(Long id, Employee employee);
  void deleteEmployeeById(Long id);

}
