package com.juan;

import java.io.IOException;
import javafx.fxml.FXML;

public class MainMenuController {

    @FXML
    private void switchToLevel() throws IOException {
        App.setRoot("level");
    }
}
