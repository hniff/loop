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
import java.util.Random;

import static com.juan.LevelController.GAME_WIDTH;

public class CompleteSubScene extends SubScene {

    private final static String FONT_PATH = "src/main/resources/com/juan/fonts/Minecraft.ttf";
    private final static int COMP_WIDTH = GAME_WIDTH + 200;
    private final static int COMP_HEIGHT = 100;
    private boolean isHidden;
    Random rand = new Random();

    public CompleteSubScene() {
        super(new AnchorPane(), COMP_WIDTH, COMP_HEIGHT);
        prefWidth(COMP_WIDTH);
        prefHeight(COMP_HEIGHT);

        Rectangle bg = new Rectangle(COMP_WIDTH + 200, COMP_HEIGHT + 200);
        bg.setFill(Color.web("black", 0.0));

        AnchorPane top = (AnchorPane) this.getRoot();
        top.setStyle("-fx-background-color: transparent");

        String[] list = {"GREAT", "NICE", "GOOD JOB", "RIL CUY", "GGWP"};
        int n = rand.nextInt(list.length);
        Label label = new Label(list[n]);
        label.setMaxWidth(Double.MAX_VALUE);
        AnchorPane.setLeftAnchor(label, 0.0);
        AnchorPane.setRightAnchor(label, 0.0);
        label.setAlignment(Pos.CENTER);
        label.setLayoutY(40);
        label.setTextFill(Color.WHITE);
        try {
            label.setFont(Font.loadFont(new FileInputStream(FONT_PATH),30));
        } catch (FileNotFoundException e) {
            label.setFont(Font.font("Verdana", 20));
        }

        top.getChildren().addAll(bg, label);

        setLayoutX(0);
        setLayoutY(-100);
    }

    public void moveSubScene() {
        TranslateTransition transition = new TranslateTransition();
        transition.setDuration(Duration.seconds(0.3));
        transition.setNode(this);

        if (isHidden) {
            transition.setToY(100);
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
