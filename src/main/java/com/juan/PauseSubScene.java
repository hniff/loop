package com.juan;

import javafx.animation.TranslateTransition;
import javafx.scene.SubScene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

import static com.juan.LevelController.GAME_WIDTH;
import static com.juan.LevelController.GAME_HEIGHT;

public class PauseSubScene extends SubScene {

    private final static String FONT_PATH = "src/main/resources/com/juan/fonts/Minecraft.ttf";
    private final static String BACKGROUND_IMAGE = "src/main/resources/com/juan/img/brown_pressed.png";
    private final static int PAUSE_WIDTH = GAME_WIDTH + 200;
    private final static int PAUSE_HEIGHT = GAME_HEIGHT + 300;

    private boolean isHidden;

    public PauseSubScene() {
        super(new AnchorPane(), PAUSE_WIDTH, PAUSE_HEIGHT);
        prefWidth(PAUSE_WIDTH);
        prefHeight(PAUSE_HEIGHT);

        /*Image image = null;
        try {
            image = new Image(new FileInputStream(BACKGROUND_IMAGE), GAME_WIDTH, GAME_HEIGHT, false, true);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }*/

        Rectangle bg = new Rectangle(PAUSE_WIDTH + 200, PAUSE_HEIGHT + 200);
        bg.setFill(Color.web("black", 0.7));

        AnchorPane root3 = (AnchorPane) this.getRoot();
        root3.setStyle("-fx-background-color: transparent");
        root3.getChildren().add(bg);

        setLayoutX(GAME_WIDTH + 200);
        setLayoutY(0);

    }

    public void moveSubScene() {
        TranslateTransition transition = new TranslateTransition();
        transition.setDuration(Duration.seconds(0.3));
        transition.setNode(this);

        if (isHidden) {
            transition.setToX(-GAME_WIDTH - 200);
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
