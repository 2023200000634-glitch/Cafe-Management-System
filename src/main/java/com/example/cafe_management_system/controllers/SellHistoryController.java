package com.example.cafe_management_system.controllers;

import com.example.cafe_management_system.Cafe_management;
import com.example.cafe_management_system.models.Product;
import com.example.cafe_management_system.models.SellProduct;
import com.example.cafe_management_system.services.MenuOrderService;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ResourceBundle;

public class SellHistoryController implements Initializable {
    public TextField searchBox;
    @FXML
    private TableColumn<SellProduct, String> CashierColumn;

    @FXML
    private TableColumn<SellProduct, String> DateColumn;

    @FXML
    private TableColumn<SellProduct, Number> TotalColumn;

    @FXML
    private TableColumn<SellProduct, String> customerNumberColumn;

    @FXML
    private Button dashboardButton;

    @FXML
    private Button employeesButton;

    @FXML
    private Button inventoryButton;

    @FXML
    private Button menuButton;

    @FXML
    private TableColumn<SellProduct, Number> orderColumn;

    @FXML
    private Button sellHistoryButton;

    @FXML
    private TableView<SellProduct> sellHistoryTable;

    @FXML
    private Button signOutButton;

    @FXML
    private AnchorPane titlePane;

    @FXML
    private Label usenNameLabel;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        MenuOrderService menuOrderService=new MenuOrderService();
        ObservableList<SellProduct> sellProductObservableList= FXCollections.observableArrayList();
        sellProductObservableList.addAll(menuOrderService.loadData());

        tableView();
        sellHistoryTable.setItems(sellProductObservableList);

        FilteredList<SellProduct> filterList=new FilteredList<>(sellProductObservableList);
        searchBox.textProperty().addListener((observableValue, oldValue, newValue) ->
        {
            String filter=newValue==null? "":newValue.toLowerCase();
            filterList.setPredicate(product->
            {
                if(filter==null||filter.isEmpty())
                    return true;
                return product.getCashier().toLowerCase().contains(filter)
                        ||
                        product.getCustomerNumber().toLowerCase().contains(filter)
                        ||
                       String.valueOf(product.getOrderId()).contains(filter)
                        ||
                        String.valueOf(product.getDate()).contains(filter);


            });
        });
        sellHistoryTable.setItems(filterList);







    }
    private void tableView(){
        orderColumn.setCellValueFactory(p->  new SimpleIntegerProperty(p.getValue().getOrderId()));
        customerNumberColumn.setCellValueFactory(p-> new SimpleStringProperty(p.getValue().getCustomerNumber()));
        TotalColumn.setCellValueFactory(p->new SimpleDoubleProperty(p.getValue().getTotal()));
        DateColumn.setCellValueFactory(p->new SimpleStringProperty(String.valueOf(p.getValue().getDate())));
        CashierColumn.setCellValueFactory(p->new SimpleStringProperty(p.getValue().getCashier()));
    }

    @FXML
    void dashboard(ActionEvent event) throws IOException {
        Cafe_management.sceneChange("dashboard");

    }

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
    void sellHistory(ActionEvent event) {


    }

    @FXML
    void signOut(ActionEvent event) throws IOException {
        Cafe_management.sceneChange("login");

    }


}
