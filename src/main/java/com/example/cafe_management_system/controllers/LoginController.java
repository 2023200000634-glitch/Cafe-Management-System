package com.example.cafe_management_system.controllers;

import com.example.cafe_management_system.Cafe_management;
import javafx.animation.TranslateTransition;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class LoginController implements Initializable {

    @FXML
    private TextField f_answer;

    @FXML
    private ChoiceBox<String> f_questionBox;

    @FXML
    private TextField f_usernameField;

    @FXML
    private Button forgetButton;

    @FXML
    private AnchorPane forgetPasswordPane;

    @FXML
    private Button getPasswordButton;

    @FXML
    private Button loginButton;

    @FXML
    private AnchorPane loginPane;

    @FXML
    private AnchorPane logoPane;

    @FXML
    private PasswordField passwordField;

    @FXML
    private TextField usernameField;


    public  static String loginUser;

    @FXML
    void BackToLogin(ActionEvent event) {
        TranslateTransition slider=new TranslateTransition();
        slider.setNode(logoPane);
        slider.setToX(0);
        slider.setDuration(Duration.seconds(.5));

        slider.setOnFinished((ActionEvent e)->{
            forgetPasswordPane.setVisible(false);
            loginPane.setVisible(true);
        });
        slider.play();



    }

    @FXML
    void ForgetPassword(ActionEvent event) {
        TranslateTransition slider=new TranslateTransition();
        slider.setNode(logoPane);
        slider.setToX(550);
        slider.setDuration(Duration.seconds(.5));

        slider.setOnFinished((ActionEvent e)->{
            loginPane.setVisible(false);
            forgetPasswordPane.setVisible(true);
        });
        slider.play();



    }

    @FXML
    void GetPassword(ActionEvent event) {
//        String inputUsername=f_usernameField.getText().trim();
//        String inputQuestion=f_questionBox.getValue();
//        String inputAnswer=f_answer.getText();
//
//        try{
//            Connection connection= DriverManager.getConnection("jdbc:mysql://localhost:3306/cafe_management_system","root","11753#");
//
//            String sql="Select * from admins where  user_name= ? , Sequrity_Question= ? and answer=? ";
//            PreparedStatement preparedStatement= connection.prepareStatement(sql);
//            preparedStatement.setString(1,inputUsername);
//            preparedStatement.setString(2,inputQuestion);
//            preparedStatement.setString(2,inputAnswer);
//
//            ResultSet result = preparedStatement.executeQuery();
//            if (result.next()) {
//                System.out.println("Found");
////                String sql1="select password from admins where username=?";
////                preparedStatement.setString(1,inputUsername);
////
////                ResultSet res= preparedStatement.executeQuery();
////                System.out.println(res);
//            }
//            else
//                System.out.println("error");
//
//
//
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//



    }

    @FXML
    void Login(ActionEvent event) {

        String inputUsername=usernameField.getText().trim();
        String inputPassword=passwordField.getText().trim();

        try{
            Connection connection= DriverManager.getConnection("jdbc:mysql://localhost:3306/cafe_management_system","root","11753#");

            System.out.println("connected");
            String sql="Select * from admins where  user_name= ? and password= ?";
            PreparedStatement preparedStatement= connection.prepareStatement(sql);
            preparedStatement.setString(1,inputUsername);
            preparedStatement.setString(2,inputPassword);

            ResultSet result = preparedStatement.executeQuery();

            if (result.next()) {
                loginUser=inputUsername;
                Cafe_management.sceneChange("dashboard");
            }
            else
            {
                System.out.println("Error");
            }




        } catch (SQLException | IOException e) {
            throw new RuntimeException(e);
        }


    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ObservableList<String> questions= FXCollections.observableArrayList(
                "1. What is your mother’s middle name?",
                "2. What was the name of your first pet?",
                "3. What is your favorite colour?",
                "4. What was the name of your first school?",
                "5. What city were you born in?",
                "6. What is your favorite food?",
                "7. What is your father’s middle name?",
                "8. What was your childhood nickname?",
                "9. What is your favorite book or movie?",
                "10 What was the model of your first car?");

        f_questionBox.setItems(questions);


    }
}
