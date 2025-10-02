package com.example.cafe_management_system.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.ImageView;

public class EmployeeManagementController {

    @FXML
    private TextArea addressField;

    @FXML
    private CheckBox allowSelect;

    @FXML
    private Label birthDateError;

    @FXML
    private DatePicker birthDatePicker;

    @FXML
    private Label genderError;

    @FXML
    private ToggleGroup genderToggle;

    @FXML
    private Label idError;

    @FXML
    private TextField idField;

    @FXML
    private Label imageError;

    @FXML
    private ImageView imageView;

    @FXML
    private TextField naionalidField;

    @FXML
    private Label nameError;

    @FXML
    private TextField nameField;

    @FXML
    private Label nationalIdError;

    @FXML
    private Label numberError;

    @FXML
    private TextField numberField;

    @FXML
    private Label passwordError;

    @FXML
    private TextField passwordField;

    @FXML
    private Label passwordText;

    @FXML
    private ChoiceBox<?> postBox;

    @FXML
    private Label postError;

    @FXML
    private Label salaryError;

    @FXML
    private Slider salarySlider;

    @FXML
    private Label usernameError;

    @FXML
    private TextField usernameField;

    @FXML
    private Label usernameText;

    @FXML
    void SaveEmployee(ActionEvent event) {

    }

    @FXML
    void UploadImage(ActionEvent event) {

    }

}
