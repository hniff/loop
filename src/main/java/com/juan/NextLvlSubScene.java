package com.juan;

import javafx.animation.TranslateTransition;
import javafx.scene.SubScene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

import static com.juan.LevelController.GAME_WIDTH;
import static com.juan.LevelController.GAME_HEIGHT;

public class NextLvlSubScene extends SubScene {
    
    private final static int NEXT_WIDTH = GAME_WIDTH + 200;
    private final static int NEXT_HEIGHT = GAME_HEIGHT + 200;
    private boolean isHidden;

    public NextLvlSubScene() {
        super(new AnchorPane(), NEXT_WIDTH, NEXT_HEIGHT);
        prefWidth(NEXT_WIDTH);
        prefHeight(NEXT_HEIGHT);

        Rectangle bg = new Rectangle(NEXT_WIDTH + 200, NEXT_HEIGHT + 200);
        bg.setFill(Color.web("black", 0.0));

        AnchorPane root = (AnchorPane) this.getRoot();
        root.setStyle("-fx-background-color: transparent");

        root.getChildren().add(bg);

        setLayoutX(0);
        setLayoutY(1100);

    }

    public void moveSubScene() {
        TranslateTransition transition = new TranslateTransition();
        transition.setDuration(Duration.seconds(0.8));
        transition.setNode(this);

        if (isHidden) {
            transition.setToY(-1000);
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
