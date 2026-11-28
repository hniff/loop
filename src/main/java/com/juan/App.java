package com.juan;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        MainMenuController main_menu = new MainMenuController();
        stage = main_menu.getMainStage();
        stage.setTitle("InfinityLoop");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}