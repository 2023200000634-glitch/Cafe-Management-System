package com.example.cafe_management_system.controllers;

import com.example.cafe_management_system.models.Product;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

public class ProductCardController {

    @FXML private Button addButton;
    @FXML private AnchorPane cardForm;
    @FXML private ImageView imageView;
    @FXML private Label nameLabel;
    @FXML private Label priceLabel;
    @FXML private Spinner<Integer> spinner;

    private Product product;
    private MenuOrderController menuController;

    public void setData(Product product, MenuOrderController menuController) {
        this.product = product;
        this.menuController = menuController;

        nameLabel.setText(product.getProductName());
        priceLabel.setText(String.format("%.2f", product.getPrice()));

        if (product.getImagePath() != null && !product.getImagePath().isEmpty()) {
            Image image = new Image("file:" + product.getImagePath());
            imageView.setImage(image);
        }

        spinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100, 1));
    }

    @FXML
    void add(ActionEvent event) {
        Double quantity = Double.valueOf(spinner.getValue());
        menuController.addToOrder(product, quantity);
    }
}
