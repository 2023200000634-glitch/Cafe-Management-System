package com.example.cafe_management_system.controllers;

import com.example.cafe_management_system.Cafe_management;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.chart.AreaChart;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class DashboardController {

    @FXML
    private CategoryAxis areaXaxis;

    @FXML
    private NumberAxis areaYaxis;

    @FXML
    private CategoryAxis barXaxis;

    @FXML
    private NumberAxis barYaxis;

    @FXML
    private BarChart<?, ?> customerChart;

    @FXML
    private Button dashboardButton;

    @FXML
    private Button employeesButton;

    @FXML
    private AreaChart<?, ?> incomeChart;

    @FXML
    private Button inventoryButton;

    @FXML
    private Button menuButton;

    @FXML
    private Label mostSoldItems;

    @FXML
    private Label numberOfCustomers;

    @FXML
    private Label numberOfSold;

    @FXML
    private Button sellHistoryButton;

    @FXML
    private Button signOutButton;

    @FXML
    private AnchorPane titlePane;

    @FXML
    private Label todayIncome;

    @FXML
    private Label totalIncome;

    @FXML
    private Label usenNameLabel;

    @FXML
    void dashboard(ActionEvent event) {}

    @FXML
    void employees(ActionEvent event) throws IOException {
        Cafe_management.sceneChange("employeeManagement");

    }

    @FXML
    void inventory(ActionEvent event) throws IOException {
        Cafe_management.sceneChange("inventory");

    }

    @FXML
    void menuAndOrder(ActionEvent event) throws IOException {
        Cafe_management.sceneChange("menu&Order");


    }

    @FXML
    void sellHistory(ActionEvent event) throws IOException {
        Cafe_management.sceneChange("sellHistory");


    }

    @FXML
    void signOut(ActionEvent event) {
        try {
            Cafe_management.sceneChange("logIn");
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}
