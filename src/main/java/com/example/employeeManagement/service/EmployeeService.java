package com.example.employeeManagement.service;

import com.example.employeeManagement.entity.Employee;
import com.example.employeeManagement.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    public Employee saveEmployee(Employee employee){
        return repository.save(employee);
    }

    public List<Employee> getAllEmployees(){
        return repository.findAll();
    }
    public  Employee getById(int id){
        return repository.findById(id).orElse(null);
    }
    public void deleteEmployee(int id){
        repository.deleteById(id);
        System.out.println("deleted SuccessFully");
    }
    public List<Employee> getEmployeeByDepartment(String department){
        return repository.findByDepartment(department);
    }
}
