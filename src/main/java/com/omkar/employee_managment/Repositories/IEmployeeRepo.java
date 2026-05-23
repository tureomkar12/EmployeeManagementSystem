package com.omkar.employee_managment.Repositories;

import com.omkar.employee_managment.Entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IEmployeeRepo  extends JpaRepository<Employee,Integer> {
}
