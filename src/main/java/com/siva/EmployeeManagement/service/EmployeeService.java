package com.siva.EmployeeManagement.service;

import com.siva.EmployeeManagement.entity.Employee;
import com.siva.EmployeeManagement.repository.EmployeeRepository;
import jakarta.persistence.metamodel.SingularAttribute;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.AbstractPersistable;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeerepository ;

    public List<Employee> getAll(){
        return employeerepository.findAll();
    }
    public Employee getEmployeeById(Long id){
        return employeerepository.findById(id).orElse(null);
    }
    public Employee addEmployee(Employee employee) {
        return employeerepository.save(employee);
    }
   public Employee updateEmployeeById(Long id , Employee employee){
        return employeerepository. save(employee);

   }
   public String deleteEmployeeById(Long id){
        employeerepository.deleteById(id);
        return "Deleted Successfully";
   }


    public String updateEmployeeById(SingularAttribute<AbstractPersistable, Serializable> id) {

        return "";
    }
}
