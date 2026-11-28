package com.juan;

import javafx.animation.RotateTransition;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import static com.juan.LevelController.TILE_SIZE;

public class Piece extends ImageView {

    private final int x, y;
    
    public int north, east, south, west;
    public float speed = 50;
    public static int numLevel = 0;

    public Piece(int x, int y, PieceType piece) {
        Image image = null;
        try {
            image = new Image(new FileInputStream(piece.getPath()));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        this.setImage(image);
        //this.setEffect(new Glow());

        this.setX(x * TILE_SIZE);
        this.setY(y * TILE_SIZE);

        this.setFitWidth(TILE_SIZE);
        this.setFitHeight(TILE_SIZE);
        this.setPickOnBounds(true);

        this.x = x;
        this.y = y;

        this.north = piece.getNorth();
        this.east = piece.getEast();
        this.south = piece.getSouth();
        this.west = piece.getWest();

        this.setOnMouseClicked(event -> onMouseClicked());
    }

    public void onMouseClicked() {
        int diff = -LevelController.QuickSweep(x,y);
        rotatePieceTransition();
        //PuzzleApplication.Puzzle.curValue = PuzzleApplication.Sweep();
        diff += LevelController.QuickSweep(x,y);
        LevelController.Puzzle.curValue += diff;
        System.out.println("Win Value\t: " + LevelController.Puzzle.winValue);
        System.out.println("Cur Value\t: " + LevelController.Puzzle.curValue);
        System.out.println(" ");

        // if (LevelController.Puzzle.curValue == LevelController.Puzzle.winValue) {
        //     LevelController.complete.moveSubScene();
        //     LevelController.next.moveSubScene();
        //     LevelController.numLevel++;
        // }
    }

    public void rotatePieceTransition() {
        this.setDisable(true);
        rotateValues();

        RotateTransition rotateTransition = new RotateTransition(Duration.millis(speed), this);
        rotateTransition.setByAngle(90);

        rotateTransition.setOnFinished(event -> this.setDisable(false)); // Enable interaction after animation
        rotateTransition.play();
    }

    public void rotatePiece() {
        rotateValues();
        this.setRotate((this.getRotate() + 90) % 360);
    }

    public void rotateValues() {

        int temp = north;
        north = west;
        west = south;
        south = east;
        east = temp;

        /*System.out.println("north\t: "+north);
        System.out.println("east\t: "+east);
        System.out.println("south\t: "+south);
        System.out.println("west\t: "+west);
        System.out.println(" ");*/

    }

    public int getNorth() {
        return north;
    }

    public int getEast() {
        return east;
    }

    public int getSouth() {
        return south;
    }

    public int getWest() {
        return west;
    }

}
