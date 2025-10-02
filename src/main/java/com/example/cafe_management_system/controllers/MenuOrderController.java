package com.example.cafe_management_system.controllers;

import com.example.cafe_management_system.Cafe_management;
import com.example.cafe_management_system.models.OrderItem;
import com.example.cafe_management_system.models.Product;
import com.example.cafe_management_system.models.SellProduct;
import com.example.cafe_management_system.services.MenuOrderService;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.TilePane;
import com.example.cafe_management_system.services.InventoryService;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

public class MenuOrderController implements Initializable {
    @FXML
    private TilePane menuTilePane;

    @FXML
    private Label changeLabel;

    @FXML
    private TextField customerNumberField;

    @FXML
    private Button dashboardButton;

    @FXML
    private Button employeesButton;

    @FXML
    private Button inventoryButton;

    @FXML
    private Button menuButton;



    @FXML
    private TableColumn<OrderItem, Number> orderPriceColumn;

    @FXML
    private TableColumn<OrderItem, Number> orderQuantityColumn;

    @FXML
    private TableView<OrderItem> orderTable;

    @FXML
    private Label orderTotalLabel;

    @FXML
    private TextField payAmountField;

    @FXML
    private Button payButton;

    @FXML
    private TableColumn<OrderItem, String> productNameColumn;

    @FXML
    private Button recieptButton;

    @FXML
    private Button removeButton;

    @FXML
    private Button sellHistoryButton;

    @FXML
    private Button signOutButton;

    @FXML
    private AnchorPane titlePane;

    @FXML
    private Label usenNameLabel;

    private ObservableList<OrderItem> orderList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        productNameColumn.setCellValueFactory(product -> new SimpleStringProperty(product.getValue().getName()));
        orderQuantityColumn.setCellValueFactory(product -> new SimpleDoubleProperty(product.getValue().getQuantity()));
        orderPriceColumn.setCellValueFactory(product -> new SimpleDoubleProperty(product.getValue().getPrice()));

        orderTable.setItems(orderList);

        // Load products from database into menuGrid
        loadProductsToMenu();
    }
    private void loadProductsToMenu() {
        InventoryService inventoryService=new InventoryService();
        List<Product> products = inventoryService.loadData();
        int column = 0;
        int row = 0;

        for (Product product : products) {
            try {
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/cafe_management_system/productCard.fxml"));
                AnchorPane card = fxmlLoader.load();

                ProductCardController controller = fxmlLoader.getController();
                controller.setData(product,this);
                row++;
                if (row == 3) {
                    row = 0;
                    column++;
                }

                menuTilePane.getChildren().add(card);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }



    public void addToOrder(Product product, Double quantity) {
        for (OrderItem item : orderList) {
            if (item.getName().equals(product.getProductName())) {
                item.setQuantity(item.getQuantity() + quantity);
                updateTotal();
                orderTable.refresh();
                return;
            }
        }
        orderList.add(new OrderItem(product.getProductName(), product.getPrice(), quantity));
        updateTotal();
    }

    private void updateTotal() {
        double total = 0;
        for (OrderItem item : orderTable.getItems()) {
            total += item.getPrice() * item.getQuantity(); // quantity from spinner/addToOrder
        }
        orderTotalLabel.setText(String.format("%.2f", total));
    }
    @FXML
    void dashboard(ActionEvent event) throws IOException {
        Cafe_management.sceneChange("dashboard");

    }

    @FXML
    void employees(ActionEvent event) throws IOException {
        Cafe_management.sceneChange("employee");

    }

    @FXML
    void inventory(ActionEvent event) throws IOException {
        Cafe_management.sceneChange("inventory");

    }

    @FXML
    void menuAndOrder(ActionEvent event) {


    }

    @FXML
    void payBill(ActionEvent event) {
        try {
            double pay = Double.parseDouble(payAmountField.getText());
            double total = orderList.stream()
                    .mapToDouble(item -> item.getPrice() * item.getQuantity())
                    .sum();

            double change = pay - total;
            changeLabel.setText(String.format("%.2f", change));

            MenuOrderService menuOrderService=new MenuOrderService();
            menuOrderService.saveSell(new SellProduct(customerNumberField.getText(),total, LocalDate.now(),LoginController.loginUser));
        } catch (NumberFormatException e) {
            changeLabel.setText("Invalid amount");
        }

    }

    @FXML
    void recipetOfPayment(ActionEvent event) {


    }

    @FXML
    void removeOrder(ActionEvent event) {
        OrderItem selected = orderTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            orderList.remove(selected);
            updateTotal();
        }

    }

    @FXML
    void sellHistory(ActionEvent event) throws IOException {
        Cafe_management.sceneChange("sellHistory");

    }

    @FXML
    void signOut(ActionEvent event) throws IOException {
        LoginController.loginUser=null;
        Cafe_management.sceneChange("login");
    }

}
