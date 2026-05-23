package com.omkar.employee_managment.Controllers;

import com.omkar.employee_managment.Entities.Employee;
import com.omkar.employee_managment.Services.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    //Save Employees
@PostMapping
    public ResponseEntity<Employee> SaveEmplyees(@RequestBody Employee employees){
       Employee saveEmployees= employeeService.SaveEmployees(employees);
        return ResponseEntity.ok(saveEmployees);
    }
@GetMapping
    public  ResponseEntity<List<Employee>> GetAllEmplyees(){
        List<Employee> employeeList=employeeService.GetAllEmplyees();

        return ResponseEntity.ok(employeeList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeesById(@PathVariable("id") Integer empId) {

        Employee empById= employeeService.GetEmplyeeById(empId);

        return ResponseEntity.ok(empById);
    }
    @DeleteMapping("/{id}")
        public ResponseEntity<String> deleteEmployeeById(@PathVariable("id") Integer empId) {

            String empByIdDel = employeeService.DeleteEmployees(empId);

            return ResponseEntity.ok(empByIdDel);
        }





}
