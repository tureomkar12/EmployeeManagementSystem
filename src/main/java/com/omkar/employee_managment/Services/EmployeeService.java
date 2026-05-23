package com.omkar.employee_managment.Services;

import com.omkar.employee_managment.Entities.Employee;
import com.omkar.employee_managment.Repositories.IEmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    IEmployeeRepo employeeRepo;

    public EmployeeService(IEmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    //Save Employees
    public Employee SaveEmployees(Employee employees)
    {
        return employeeRepo.save(employees);
    }

    //Get All Emplyees

    public List<Employee> GetAllEmplyees(){
         return employeeRepo.findAll();
    }


    //Get Employee By Id

    public Employee GetEmplyeeById(Integer Emp_Id){
        return  employeeRepo.findById(Emp_Id).orElse(null);
    }

    //Update Emplyees

    public Employee Update_Employees(Employee employees){
        return employeeRepo.save(employees);
    }

    //Delete Employees

    public  String DeleteEmployees(Integer Emp_id){
        Employee employee = employeeRepo.findById(Emp_id).orElse(null);

        if (employee != null) {

            String empName = employee.getEmp_Name();

            employeeRepo.deleteById(Emp_id);

            return empName + " deleted successfully";
        }

        return "Employee not found";
    }
}
