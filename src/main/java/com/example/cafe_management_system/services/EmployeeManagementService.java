package com.example.cafe_management_system.services;

import com.example.cafe_management_system.models.Employee;
import com.example.cafe_management_system.models.Product;
import com.example.cafe_management_system.utility.ConnectionSingleton;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmployeeManagementService {


public boolean addEmployee(Employee employee){
    String query = "INSERT INTO employees (name, birth_date, gender, national_id, phone_number, " +
            "present_address, salary, join_date, role, shift, status) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    try (
            Connection connection = ConnectionSingleton.getConnection();

            PreparedStatement preparedStatement = connection.prepareStatement(query)) {

        preparedStatement.setString(1, employee.getName());
        preparedStatement.setDate(2, java.sql.Date.valueOf(employee.getBirthDate()));
        preparedStatement.setString(3, employee.getGender());
        preparedStatement.setString(4, employee.getNationalId());
        preparedStatement.setString(5, employee.getPhoneNumber());
        preparedStatement.setString(6, employee.getPresentAddress());
        preparedStatement.setDouble(7, employee.getSalary());
        preparedStatement.setDate(8, java.sql.Date.valueOf(employee.getJoinDate()));
        preparedStatement.setString(9, employee.getRole());
        preparedStatement.setString(10, employee.getShift());
        preparedStatement.setString(11, employee.getStatus());

       if (preparedStatement.executeUpdate()!=0){

            return true;
    }

} catch (SQLException e) {
        e.printStackTrace();
    }
    return false;
}

    public List<Employee> loadData() {
        List<Employee> employeeList = new ArrayList<>();
        try {
            Connection connection = ConnectionSingleton.getConnection();
            String sql = "SELECT * FROM employees";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                int id = resultSet.getInt(1);
                String name = resultSet.getString(2).trim();
                LocalDate birthDate = resultSet.getDate(3).toLocalDate();
                String gender = resultSet.getString(4).trim();
                String nationalId = resultSet.getString(5);
                String phoneNumber = resultSet.getString(6);
                String presentAddress = resultSet.getString(7);
                double salary = resultSet.getDouble(8);
                LocalDate joinDate = resultSet.getDate(9).toLocalDate();
                String role = resultSet.getString(10);
                String shift = resultSet.getString(11);
                String status = resultSet.getString(12);

                employeeList.add(new Employee(id, name, birthDate, gender, nationalId, phoneNumber,
                        presentAddress, salary, joinDate, role, shift, status));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return employeeList;
    }



}
