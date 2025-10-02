package com.example.cafe_management_system.services;

import com.example.cafe_management_system.models.Product;
import com.example.cafe_management_system.models.SellProduct;
import com.example.cafe_management_system.utility.ConnectionSingleton;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MenuOrderService {
    public  void saveSell(SellProduct product){
        try{
            Connection connection = ConnectionSingleton.getConnection();
            String sql="INSERT INTO sellHistory(customerNumber,total,date,cashier) VALUES(?,?,?,?)";
            PreparedStatement preparedStatement= connection.prepareStatement(sql);
            preparedStatement.setString(1, product.getCustomerNumber());
            preparedStatement.setDouble(2, product.getTotal());
            preparedStatement.setDate(3, Date.valueOf(product.getDate()) );
            preparedStatement.setString(4,product.getCashier());

            preparedStatement.executeUpdate();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public List<SellProduct> loadData(){

        List<SellProduct>sellProductList= new ArrayList<>();
        try {
            {
                Connection connection = ConnectionSingleton.getConnection();
                String sql = "SELECT * FROM sellHistory";
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    int orderId = resultSet.getInt(1);
                    String customerNumber = resultSet.getString(2);
                    double total = resultSet.getDouble(3);
                    LocalDate date = resultSet.getDate(4).toLocalDate();
                    String cashier = resultSet.getString(5);

                    sellProductList.add(new SellProduct(orderId, customerNumber, total, date, cashier));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return sellProductList;
    }


}
