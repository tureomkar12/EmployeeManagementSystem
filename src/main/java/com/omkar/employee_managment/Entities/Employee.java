package com.omkar.employee_managment.Entities;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "employees")
public class Employee {

    public Employee() {

    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer emp_Id;

    private String tusr;

    private  String emp_Name;

    private String email_Id;

    private  String emp_Address;

    private Boolean active;

    private LocalDate dateOfJoining;

    private LocalDate dateOfBirth;

    private  Long emp_Salary;

    private String department;

    private String designation;

    private String managerName;

    private String maritalStatus;

    private Integer experienceYears;

    public Integer getEmp_Id() {
        return emp_Id;
    }

    public void setEmp_Id(Integer emp_Id) {
        emp_Id = emp_Id;
    }

    public String getTusr() {
        return tusr;
    }

    public void setTusr(String tusr) {
        tusr = tusr;
    }

    public String getEmp_Name() {
        return emp_Name;
    }

    public void setEmp_Name(String emp_Name) {
        emp_Name = emp_Name;
    }

    public String getEmail_Id() {
        return email_Id;
    }

    public void setEmail_Id(String email_Id) {
        email_Id = email_Id;
    }

    public String getEmp_Address() {
        return emp_Address;
    }

    public void setEmp_Address(String emp_Address) {
        emp_Address = emp_Address;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public LocalDate getDateOfJoining() {
        return dateOfJoining;
    }

    public void setDateOfJoining(LocalDate dateOfJoining) {
        this.dateOfJoining = dateOfJoining;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public Long getEmp_Salary() {
        return emp_Salary;
    }

    public void setEmp_Salary(Long emp_Salary) {
        emp_Salary = emp_Salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getManagerName() {
        return managerName;
    }

    public void setManagerName(String managerName) {
        this.managerName = managerName;
    }

    public String getMaritalStatus() {
        return maritalStatus;
    }

    public void setMaritalStatus(String maritalStatus) {
        this.maritalStatus = maritalStatus;
    }

    public Integer getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(Integer experienceYears) {
        this.experienceYears = experienceYears;
    }

    public Employee(Integer emp_Id, String tusr, String emp_Name, String email_Id, String emp_Address, Boolean active, LocalDate dateOfJoining, LocalDate dateOfBirth, Long emp_Salary, String department, String designation, String managerName, String maritalStatus, Integer experienceYears) {
        this.emp_Id = emp_Id;
        this.tusr = tusr;
        this.emp_Name = emp_Name;
        this.email_Id = email_Id;
        this.emp_Address = emp_Address;
        this.active = active;
        this.dateOfJoining = dateOfJoining;
        this.dateOfBirth = dateOfBirth;
        this.emp_Salary = emp_Salary;
        this.department = department;
        this.designation = designation;
        this.managerName = managerName;
        this.maritalStatus = maritalStatus;
        this.experienceYears = experienceYears;
    }
}
