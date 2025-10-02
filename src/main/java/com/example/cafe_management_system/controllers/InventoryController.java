package com.example.cafe_management_system.controllers;

import com.example.cafe_management_system.Cafe_management;
import com.example.cafe_management_system.models.Product;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import com.example.cafe_management_system.services.InventoryService;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;


//import static com.example.cafe_management_system.services.InventoryService.loadData;

public class InventoryController implements Initializable {

    @FXML public Button clearButton;
    @FXML public Button dashboardButton;
    @FXML public Button employeesButton;
    @FXML public Button inventoryButton;
    @FXML public TableView<Product> inventoryTable;
    @FXML public Button menuButton;
    @FXML public TableColumn<Product, Number> priceColumn;
    @FXML public Button productAddButton;
    @FXML public Button productDeleteButton;
    @FXML public AnchorPane productDetailsPane;
    @FXML public TableColumn<Product, String> productIdColumn;
    @FXML public TextField productIdField;
    @FXML public Button productImageImportButton;
    @FXML public ImageView productImageView;
    @FXML public TableColumn<Product, String> productNameColumn;
    @FXML public TextField productNameField;
    @FXML public Button productUpdateButton;
    @FXML public TextField productpriceField;
    @FXML public ChoiceBox<String> productstatusChoiceBox;
    @FXML public TextField productstockField;
    @FXML public ChoiceBox<String> producttypeChoicebox;
    @FXML public TextField searchBoxField;
    @FXML public Button sellHistoryButton;
    @FXML public Button signOutButton;
    @FXML public TableColumn<Product, String> statusColumn;
    @FXML public TableColumn<Product, Number> stockColumn;
    @FXML public AnchorPane titlePane;
    @FXML public TableColumn<Product, String> typeColumn;
    @FXML public Label usenNameLabel;


    InventoryService inventoryService=new InventoryService();
    public  String imagePath =null;
    public Product selected;
    public static  ObservableList <Product>productObservableList =FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ObservableList<String> productTypeObservableList= FXCollections.observableArrayList("Hot Beverages",
                                                "Cold Beverages", "Pastries & Bakery", "Snacks & Light Meals",
                                                "Desserts", "Extras / Add-ons");
        producttypeChoicebox.setItems(productTypeObservableList);

        ObservableList<String> productStatusObservableLit=FXCollections.observableArrayList(
                                            "Available", "Unavailable", "Discontinued");
        productstatusChoiceBox.setItems(productStatusObservableLit);

//InventoryService inventoryService=new InventoryService();
        productObservableList.setAll(inventoryService.loadData());
        tableSetUp();
        inventoryTable.setItems(productObservableList);
        inventoryTable.getSelectionModel().selectedItemProperty().addListener((observable,oldProducts,select)->{
            if(select!=null){
                showDetails(select);
            selected=select;}
            else
                clearProductField();
        });
      FilteredList<Product>filterList=new FilteredList<>(productObservableList);
        searchBoxField.textProperty().addListener((observableValue, oldValue, newValue) ->
                                                {
                                                    String filter=newValue==null? "":newValue.toLowerCase();
                                                    filterList.setPredicate(product->
                                                    {
                                                        if(filter==null||filter.isEmpty())
                                                            return true;
                                                        return product.getProductName().toLowerCase().contains(filter)
                                                                ||
                                                                product.getProductType().toLowerCase().contains(filter)
                                                                ||
                                                                product.getProductId().toLowerCase().contains(filter)
                                                                ||
                                                                product.getStatus().toLowerCase().contains(filter );
                                                    });
                                                });
        inventoryTable.setItems(filterList);




    }

    @FXML
    void clearProductField(ActionEvent event) {
       clearProductField();

    }

    @FXML
    void dashboard(ActionEvent event) throws IOException {
        Cafe_management.sceneChange("dashboard");

    }

    @FXML
    void employees(ActionEvent event) throws IOException {
        Cafe_management.sceneChange("EmployeeManagement");

    }

    @FXML
    void inventory(ActionEvent event) {}

    @FXML
    void menuAndOrder(ActionEvent event) throws IOException {
        Cafe_management.sceneChange("menu&Order");

    }

    @FXML
    void productAdd(ActionEvent event) {
        Product product=GetProductFromField();
//InventoryService inventoryService=new InventoryService();
        inventoryService.saveProduct(product);


        refreshTable();
        clearProductField();
    }
    public  Product GetProductFromField(){
        return new Product(productIdField.getText(),productNameField.getText(),producttypeChoicebox.getValue(),
                Double.parseDouble(productstockField.getText()),Double.parseDouble(productpriceField.getText()),
                productstatusChoiceBox.getValue(),imagePath);
    }

    @FXML
    void productImageImport(ActionEvent event) {
        FileChooser fileChooser=new FileChooser();
        fileChooser.getExtensionFilters().addAll(new FileChooser
                .ExtensionFilter("Image Files","*.png","*.jpg","*.jpeg","*.gif","*.avif"));
        Stage stage=new Stage();
        File file=fileChooser.showOpenDialog(productImageView.getScene().getWindow());

        if(file !=null)
        {
            imagePath=file.getAbsolutePath();
            Image image=new Image("file:"+imagePath);
            productImageView.setImage(image);
        }
    }

    @FXML
    void productUpdate(ActionEvent event) {
        Product product=GetProductFromField();
//        InventoryService inventoryService=new InventoryService();
        inventoryService.updateProduct(product);
        inventoryService.loadData();
        refreshTable();

        clearProductField();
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

    @FXML
    void productDelete(ActionEvent event) {
//        InventoryService inventoryService=new InventoryService();
        inventoryService.deleteProduct(selected);
        refreshTable();
        clearProductField();

    }
    public  void clearProductField(){
        productIdField.clear();
        productNameField.clear();
        producttypeChoicebox.setValue(null);
        productstockField.clear();
        productpriceField.clear();
        productstatusChoiceBox.setValue(null);
        productImageView.setImage(null);
    }

    private void tableSetUp(){
        productIdColumn.setCellValueFactory(p->  new SimpleStringProperty(p.getValue().getProductId()));
        productNameColumn.setCellValueFactory(p->new SimpleStringProperty(p.getValue().getProductName()));
        priceColumn.setCellValueFactory(p-> new SimpleDoubleProperty(p.getValue().getPrice()));
        statusColumn.setCellValueFactory(p-> new SimpleStringProperty(p.getValue().getStatus()));
        typeColumn.setCellValueFactory(p-> new SimpleStringProperty(p.getValue().getProductType()));
        stockColumn.setCellValueFactory(p-> new SimpleDoubleProperty(p.getValue().getStock()));

    }
    public void  refreshTable(){
//        InventoryService inventoryService=new InventoryService();
        productObservableList.clear();
        productObservableList.addAll(inventoryService.loadData());
    }
    public void showDetails(Product product){
        productIdField.setText(product.getProductId());
        productNameField.setText(product.getProductName());
        producttypeChoicebox.setValue(product.getProductType());
        productstockField.setText(product.getStock().toString());
        productpriceField.setText(product.getPrice().toString());
        productstatusChoiceBox.setValue(product.getStatus());
        productImageView.setImage(new Image("file:"+product.getImagePath()));
    }


}
