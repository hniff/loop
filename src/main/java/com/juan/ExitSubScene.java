package com.juan;

import javafx.animation.TranslateTransition;
import javafx.geometry.Pos;
import javafx.scene.SubScene;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.util.Duration;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import static com.juan.MainMenuController.WIDTH;
import static com.juan.MainMenuController.HEIGHT;

public class ExitSubScene extends SubScene {

    private final static String FONT_PATH = "src/main/resources/com/juan/fonts/Minecraft.ttf";
    private boolean isHidden;

    public ExitSubScene() {
        super(new AnchorPane(), WIDTH, HEIGHT);
        prefWidth(WIDTH);
        prefHeight(HEIGHT);

        Rectangle bg = new Rectangle(WIDTH, HEIGHT);
        bg.setFill(Color.web("black", 0.9));

        AnchorPane root3 = (AnchorPane) this.getRoot();
        root3.setStyle("-fx-background-color: transparent");

        Label label = new Label("ARE YOU SURE WANT TO EXIT?");
        label.setMaxWidth(Double.MAX_VALUE);
        AnchorPane.setLeftAnchor(label, 0.0);
        AnchorPane.setRightAnchor(label, 0.0);
        label.setAlignment(Pos.CENTER);
        label.setLayoutY(275);
        label.setTextFill(Color.WHITE);
        try {
            label.setFont(Font.loadFont(new FileInputStream(FONT_PATH),20));
        } catch (FileNotFoundException e) {
            label.setFont(Font.font("Verdana", 20));
        }

        root3.getChildren().addAll(bg, label);

        setLayoutX(WIDTH);
        setLayoutY(0);
    }

    public void moveSubScene() {
        TranslateTransition transition = new TranslateTransition();
        transition.setDuration(Duration.seconds(0.3));
        transition.setNode(this);

        if (isHidden) {
            transition.setToX(-WIDTH);
            isHidden = false;
        } else {
            transition.setToX(0);
            isHidden = true;
        }

        transition.play();
    }

    public AnchorPane getPane() {
        return (AnchorPane) this.getRoot();
    }
    
}
