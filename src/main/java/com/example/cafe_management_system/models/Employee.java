package com.example.cafe_management_system.models;

import java.time.LocalDate;
import java.util.Date;

public class Employee {
    private int id;
    private String name;
    private LocalDate birthDate;
    private String gender;
    private String nationalId;
    private String phoneNumber;
    private String presentAddress;
    private Double salary;
    private  LocalDate joinDate;
    private String role;
    private String shift;
    private String Status;


    public Employee(int id, String name, LocalDate birthDate, String gender,String nationalId,
                    String phoneNumber, String presentAddress, Double salary, LocalDate joinDate,
                    String role, String shift, String status) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
        this.gender = gender;
        this.nationalId = nationalId;
        this.phoneNumber = phoneNumber;
        this.presentAddress = presentAddress;
        this.salary = salary;
        this.joinDate = joinDate;
        this.role = role;
        this.shift = shift;
        Status = status;
    }

    public Employee(String name, LocalDate birthDate, String gender, String nationalId,
                    String phoneNumber, String presentAddress, Double salary, LocalDate joinDate,
                    String role, String shift, String status) {
        this.name = name;
        this.birthDate = birthDate;
        this.gender = gender;
        this.nationalId = nationalId;
        this.phoneNumber = phoneNumber;
        this.presentAddress = presentAddress;
        this.salary = salary;
        this.joinDate = joinDate;
        this.role = role;
        this.shift = shift;
        Status = status;
    }


    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public String getGender() {
        return gender;
    }

    public String getNationalId() {
        return nationalId;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getPresentAddress() {
        return presentAddress;
    }

    public Double getSalary() {
        return salary;
    }

    public LocalDate getJoinDate() {
        return joinDate;
    }

    public String getRole() {
        return role;
    }

    public String getShift() {
        return shift;
    }

    public String getStatus() {
        return Status;
    }
}
