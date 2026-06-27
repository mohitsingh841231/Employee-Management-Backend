package com.example.employeeManagement.controller;

import com.example.employeeManagement.entity.Employee;
import com.example.employeeManagement.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Employee")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @PostMapping
    public Employee fetch(@RequestBody Employee employee){
        return service.saveEmployee(employee);
    }

    @GetMapping
    public List<Employee> getAllEmployee(){
        return service.getAllEmployees();
    }

    @GetMapping("/{id}")
    public  Employee get(@PathVariable Integer id){
        return service.getById(id);
    }

    @PutMapping("{id}")
    public Employee update(@PathVariable Integer id){
        return null;
    }
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id){
        service.deleteEmployee(id);
        return "Deleted SuccessFully";
    }
    @GetMapping("/department/{department}")
    public List<Employee> getByDepartment(@PathVariable String department){
        return service.getEmployeeByDepartment(department);
    }



}
