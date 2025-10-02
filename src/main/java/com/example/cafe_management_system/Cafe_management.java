package com.example.cafe_management_system;

import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Cafe_management extends Application {

   public static Stage stage;
    @Override
    public void start(Stage stage) throws IOException {
        this.stage =stage;
        FXMLLoader fxmlLoader = new FXMLLoader(Cafe_management.class.getResource("login.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1280, 660);
        stage.setTitle("Hello!");
        stage.setScene(scene);

        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }


    public static void sceneChange(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Cafe_management.class.getResource(fxml+".fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1280, 660);
        stage.setTitle("Hello!");
        stage.setScene(scene);

        stage.show();

    }
}