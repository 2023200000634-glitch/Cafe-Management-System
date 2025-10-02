package com.example.cafe_management_system.services;

import com.example.cafe_management_system.models.Product;
import com.example.cafe_management_system.utility.ConnectionSingleton;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InventoryService  {


    public  void updateProduct(Product product) {

        try{
            Connection connection = ConnectionSingleton.getConnection();
            String sql="UPDATE product SET name=?,type=?,stock=?,price=?,status=?,imagePath=? WHERE id=?";
            PreparedStatement preparedStatement= connection.prepareStatement(sql);
            preparedStatement.setString(1, product.getProductName());
            preparedStatement.setString(2, product.getProductType());
            preparedStatement.setDouble(3,product.getStock());
            preparedStatement.setDouble(4,product.getPrice());
            preparedStatement.setString(5,product.getStatus());
            preparedStatement.setString(6, product.getImagePath());
            preparedStatement.setString(7, product.getProductId());

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public  void saveProduct(Product product){
        try{
            Connection connection = ConnectionSingleton.getConnection();
            String sql="INSERT INTO product VALUES(?,?,?,?,?,?,?)";
            PreparedStatement preparedStatement= connection.prepareStatement(sql);
            preparedStatement.setString(1, product.getProductId());
            preparedStatement.setString(2, product.getProductName());
            preparedStatement.setString(3, product.getProductType());
            preparedStatement.setDouble(4,product.getStock());
            preparedStatement.setDouble(5,product.getPrice());
            preparedStatement.setString(6,product.getStatus());
            preparedStatement.setString(7, product.getImagePath());

            preparedStatement.executeUpdate();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public  List<Product> loadData(){

        List<Product>productList= new ArrayList<>();
        try {
            {
                Connection connection = ConnectionSingleton.getConnection();
                String sql = "SELECT * FROM product";
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    String productId = resultSet.getString(1);
                    String productName = resultSet.getString(2);
                    String productType = resultSet.getString(3);
                    Double stock = resultSet.getDouble(4);
                    Double price = resultSet.getDouble(5);
                    String status = resultSet.getString(6);
                    String imagePath = resultSet.getString(7);

                    productList.add(new Product(productId, productName, productType, stock, price, status, imagePath));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return productList;
    }

    public  void deleteProduct(Product product){

        try {
            Connection connection = ConnectionSingleton.getConnection();
            String sql="DELETE FROM product WHERE id=?";
            PreparedStatement preparedStatement= connection.prepareStatement(sql);
            preparedStatement.setString(1, product.getProductId());
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }





}
