package com.example.cafe_management_system.controllers;

import com.example.cafe_management_system.Cafe_management;
import com.example.cafe_management_system.models.Employee;
import com.example.cafe_management_system.services.EmployeeManagementService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class EmployeeManagementController implements Initializable {

    @FXML
    private TextArea addressField;

    @FXML
    private Label answerLabel;

    @FXML
    private DatePicker birthDatePicker;

    @FXML
    private Button cleareButton;

    @FXML
    private Button dashboardButton;

    @FXML
    private Button deleteButton;

    @FXML
    private Button editButton;

    @FXML
    private TableView<Employee> employeeTable;

    @FXML
    private Button employeesButton;

    @FXML
    private ToggleGroup gender;

    @FXML
    private RadioButton maleRB;

    @FXML
    private RadioButton femaleRB;

    @FXML
    private TableColumn<Employee, String> genderColumn;

    @FXML
    private TableColumn<Employee, Number> idColumn;

    @FXML
    private TextField idField;

    @FXML
    private Button inventoryButton;

    @FXML
    private DatePicker joinDatePicker;

    @FXML
    private Button menuButton;

    @FXML
    private TableColumn<Employee, String> nameColumn;

    @FXML
    private TextField nameField;

    @FXML
    private TableColumn<Employee, String > nationalColumn;

    @FXML
    private TextField nationalIdField;

    @FXML
    private Label passwordLabel;

    @FXML
    private TableColumn<Employee, String > phoneColumn;

    @FXML
    private ChoiceBox<String> roleChoiceBox;

    @FXML
    private TableColumn<Employee, String> roleColumn;

    @FXML
    private TableColumn<Employee, Number> salaryColumn;

    @FXML
    private Label salaryLabel;

    @FXML
    private Slider salarySlider;

    @FXML
    private Button saveButton;

    @FXML
    private TextField searchField;

    @FXML
    private TextField  numberField;

    @FXML
    private Button sellHistoryButton;

    @FXML
    private Label sequrityQuestionLabel;

    @FXML
    private ChoiceBox<String> shiftChoiceBox;

    @FXML
    private TableColumn<Employee, String> shiftColumn;

    @FXML
    private Button signOutButton;

    @FXML
    private ChoiceBox<String> statusChoiceBox;

    @FXML
    private TableColumn<Employee, String> statusColumn;

    @FXML
    private AnchorPane titlePane;

    @FXML
    private Label usenNameLabel1;

    @FXML
    private Label usernameLabel;



    EmployeeManagementService employeeManagementService=new EmployeeManagementService();
ObservableList<Employee> employeeObservableList= FXCollections.observableArrayList();


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        roleChoiceBox.getItems().addAll("Manager", "Cashier", "Chef", "Waiter", "Cleaner");
        shiftChoiceBox.getItems().addAll("Morning", "Evening", "Night");
        statusChoiceBox.getItems().addAll("Active", "Inactive", "On Leave");


        employeeObservableList.addAll(employeeManagementService.loadData());
        tableSetUp();
        employeeTable.setItems(employeeObservableList);

    }
    @FXML
    void cleareField(ActionEvent event) {
        clearFields();

    }



    @FXML
    void deleteEmployee(ActionEvent event) {

    }

    @FXML
    void editEmployee(ActionEvent event) {

    }





    @FXML
    void saveEmployee(ActionEvent event) {

        RadioButton selectedGender = (RadioButton) gender.getSelectedToggle();
        String genderValue = selectedGender != null ? selectedGender.getText() : "";

        Employee employee=new Employee(nameField.getText(),birthDatePicker.getValue(),
             genderValue,nationalIdField.getText(),
                numberField.getText(),addressField.getText(),salarySlider.getValue(),
                joinDatePicker.getValue(),roleChoiceBox.getValue().toString(),
                shiftChoiceBox.getValue().toString(),statusChoiceBox.getValue().toString());
      if( employeeManagementService.addEmployee(employee)){
          System.out.println("Employee add successfully");
          clearFields();
      }


    }

    private void tableSetUp(){
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        genderColumn.setCellValueFactory(new PropertyValueFactory<>("gender"));
        nationalColumn.setCellValueFactory(new PropertyValueFactory<>("nationalId"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        roleColumn.setCellValueFactory(new PropertyValueFactory<>("role"));
        salaryColumn.setCellValueFactory(new PropertyValueFactory<>("salary"));
        shiftColumn.setCellValueFactory(new PropertyValueFactory<>("shift"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    private void clearFields() {
        nameField.clear();
        birthDatePicker.setValue(null);
        gender.selectToggle(null);
        nationalIdField.clear();
        numberField.clear();
        addressField.clear();
        salarySlider.setValue(salarySlider.getMin());
        joinDatePicker.setValue(null);
        roleChoiceBox.setValue(null);
        shiftChoiceBox.setValue(null);
        statusChoiceBox.setValue(null);
    }


    @FXML
    void dashboard(ActionEvent event) throws IOException {
        Cafe_management.sceneChange("dashboard");
    }

    @FXML
    void employees(ActionEvent event) throws IOException {}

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
