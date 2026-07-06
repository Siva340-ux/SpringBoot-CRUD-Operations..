package com.siva.EmployeeManagement.controller;

import com.siva.EmployeeManagement.entity.Employee;
import com.siva.EmployeeManagement.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeservice ;

    @GetMapping
    public List<Employee> getAll(){
        return employeeservice.getAll();
    }
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id){
        return employeeservice.getEmployeeById(id);
    }
    @PostMapping("/create")
    public Employee addEmployee(@RequestBody Employee employee) {
        return employeeservice.addEmployee(employee);
    }

    @PutMapping("/{id}")
    public String updateEmployeeById(@RequestBody Employee employee){
        return employeeservice.updateEmployeeById(id);
    }

    @DeleteMapping("delete/{id}")
    public String deleteEmployeeById(@PathVariable Long id){
        return employeeservice.deleteEmployeeById(id);
    }

}
