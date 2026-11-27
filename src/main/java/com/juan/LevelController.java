package com.juan;

import java.io.IOException;
import javafx.fxml.FXML;

public class LevelController {

    @FXML
    private void switchToMainMenu() throws IOException {
        App.setRoot("main_menu");
    }
}