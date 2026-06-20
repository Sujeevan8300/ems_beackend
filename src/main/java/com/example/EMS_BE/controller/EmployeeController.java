package com.example.EMS_BE.controller;

import com.example.EMS_BE.document.Employee;
import com.example.EMS_BE.service.EmployeeService;
import com.example.EMS_BE.utils.EndPointUrl;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(EndPointUrl.EMPLOYEES_URL)
@CrossOrigin()
public class EmployeeController {

  @Autowired
  private EmployeeService employeeService;

  @GetMapping(EndPointUrl.ID)
  public ResponseEntity<?> employeeGetByID(@PathVariable Long id) {
    Employee employee = employeeService.findEmployeeById(id);
    return ResponseEntity.ok().body(employee);
  }

  @GetMapping
  public ResponseEntity<?> employeeGetAll() {
    List<Employee> employees = employeeService.findAllEmployees();
    return ResponseEntity.ok().body(employees);
  }

  @PutMapping(EndPointUrl.ID)
  public ResponseEntity<?> employeeUpdate(@PathVariable Long id, @RequestBody Employee employee) {
    Employee resp = employeeService.updateEmployeeById(id, employee);
    return ResponseEntity.ok().body(resp);
  }

  @PostMapping
  public ResponseEntity<?> employeePost(@RequestBody Employee employee) {
    Employee resp = employeeService.addEmployee(employee);
    return ResponseEntity.ok().body(resp);
  }

  @DeleteMapping(EndPointUrl.ID)
  public ResponseEntity<?> employeeDeleteById(@PathVariable Long id) {
    employeeService.deleteEmployeeById(id);
    return ResponseEntity.ok().body("Delete employee successfully");
  }

}
