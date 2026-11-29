package com.juan;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.fxml.FXML;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.sql.*;
import java.time.Duration;
import java.time.Instant;
import java.util.Random;

import static com.juan.Piece.numLevel;
import static com.juan.MainMenuController.start;
import static com.juan.MainMenuController.id;

public class LevelController {

    private AnchorPane gamePane;
    private Scene gameScene;
    private Stage gameStage;
    private Stage menuStage;

    public static final int TILE_SIZE = 100;
    public static final int GAME_WIDTH = TILE_SIZE * Puzzle.width;
    public static final int GAME_HEIGHT = TILE_SIZE * Puzzle.height;

    private final static String FONT_PATH = "src/main/resources/com/juan/fonts/Minecraft.ttf";

    private PauseSubScene pause;
    static CompleteSubScene complete;
    static NextLvlSubScene next;

    Random rand = new Random();
    Database db = new Database();

    public LevelController() {
        initStage();
        createKeyListener();
    }

    private void createKeyListener() {
        gameScene.setOnKeyTyped(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent keyEvent) {
                if (keyEvent.getCode() == KeyCode.ESCAPE) {
                    pause.moveSubScene();
                }
            }
        });
    }

    private void initStage() {
        generatePuzzle();
        Puzzle.winValue = getWinValue();
        System.out.println("Win Value\t: " + Puzzle.winValue);
        Shuffle();
        Puzzle.curValue = Sweep();
        System.out.println("Cur Value\t: " + Puzzle.curValue);

        gamePane = new AnchorPane(createContent());
        gameScene = new Scene(gamePane, GAME_WIDTH + TILE_SIZE * 2, GAME_HEIGHT + TILE_SIZE * 3);
        gameStage = new Stage();
        gameStage.setScene(gameScene);
        createBackground();
        createPauseButton();
        createPauseSubScene();
        createCompleteSubScene();
        createNextLvlSubScene();
    }

    public void createNewLevel(Stage menuStage) {
        this.menuStage = menuStage;
        this.menuStage.hide();
        System.out.println("Puzzle Solved\t: " + numLevel);
        System.out.println(" ");
        gameStage.show();
    }

    public static class Puzzle {
        public static int winValue;
        public static int curValue;
        public static int width = 4;
        public static int height = 4;
        public static Piece[][] pieces;
    }

    private Parent createContent() {
        AnchorPane root = new AnchorPane();
        //root.setPrefSize(GAME_WIDTH + TILE_SIZE * 2, GAME_HEIGHT + TILE_SIZE * 2);

        root.setBackground(new Background(new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, Insets.EMPTY)));

        int curSolvedPuzzle = numLevel;
        Label label = new Label("POINTS : " + Integer.toString(curSolvedPuzzle));
        label.setTextFill(Color.WHITE);
        label.setLayoutX(5);
        label.setLayoutY(5);
        try {
            label.setFont(Font.loadFont(new FileInputStream(FONT_PATH),20));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        root.getChildren().add(label);

        Pane puzzle = new Pane();
        root.getChildren().add(puzzle);

        puzzle.setTranslateX(TILE_SIZE);
        puzzle.setTranslateY(TILE_SIZE);

        Group pieceGroup = new Group();
        puzzle.getChildren().add(pieceGroup);

        for (Piece[] pieces : Puzzle.pieces) {
            for (Piece piece : pieces) {
                pieceGroup.getChildren().add(piece);
            }
        }

        return root;
    }

    private void generatePuzzle() {
        Puzzle.pieces = new Piece[Puzzle.width][Puzzle.height];
        int tnorth, teast, tsouth, twest = 0;

        for (int h = 0; h < Puzzle.height; h++) {
            for (int w = 0; w < Puzzle.width; w++) {

                // Width Restriction
                if (w == 0) {
                    twest = 0;
                } else {
                    twest = Puzzle.pieces[w - 1][h].getEast();
                }
                if (w == Puzzle.width - 1) {
                    teast = 0;
                } else {
                    teast = rand.nextInt(2);
                }

                // Height Restriction
                if (h == 0) {
                    tnorth = 0;
                } else {
                    tnorth = Puzzle.pieces[w][h - 1].getSouth();
                }
                if (h == Puzzle.height - 1) {
                    tsouth = 0;
                } else {
                    tsouth = rand.nextInt(2);
                }

                int valueSum = tnorth + teast + tsouth + twest;

                if (valueSum == 2 && tnorth != tsouth) {
                    valueSum = 5;
                }

                Piece pc = new Piece(w, h, getType(valueSum));

                while (pc.getNorth() != tnorth || pc.getEast() != teast || pc.getSouth() != tsouth || pc.getWest() != twest)
                {
                    pc.rotatePiece();
                }

                Puzzle.pieces[w][h] = pc;

            }
        }
    }

    public PieceType getType(int val) {
        PieceType type;
        switch(val) {
            case 0:
                type = new PieceType(0,0,0,0,"src/main/resources/com/juan/img/0none.png");
                break;
            case 1:
                type = new PieceType(0,0,1,0, "src/main/resources/com/juan/img/1end.png");
                break;
            case 2:
                type = new PieceType(1,0,1,0, "src/main/resources/com/juan/img/2line.png");
                break;
            case 3:
                type = new PieceType(1,1,1,0, "src/main/resources/com/juan/img/3way.png");
                break;
            case 4:
                type = new PieceType(1,1,1,1, "src/main/resources/com/juan/img/4cross.png");
                break;
            case 5:
                type = new PieceType(0,1,1,0, "src/main/resources/com/juan/img/5corner.png");
                break;
            default:
                return null;
        }
        return type;

    }

    public int getWinValue() {
        int winValue = 0;

        for (Piece[] pieces : Puzzle.pieces) {
            for (Piece piece : pieces) {
                winValue += piece.getNorth();
                winValue += piece.getEast();
                winValue += piece.getSouth();
                winValue += piece.getWest();
            }
        }

        winValue /= 2;
        return winValue;
    }

    public void Shuffle() {
        for (int i = 0; i < Puzzle.height; i++) {
            for (int j = 0; j < Puzzle.width; j++) {
                int k = rand.nextInt(4);
                for (int x = 0; x < k; x++) {
                    Puzzle.pieces[j][i].rotatePiece();
                }
            }
        }
    }

    public static int Sweep() {
        int value = 0;

        for (int h = 0; h < Puzzle.height; h++) {
            for (int w = 0; w < Puzzle.width; w++) {
                // Compares bottom
                if (h != Puzzle.height - 1) {
                    if (Puzzle.pieces[w][h].getSouth() == 1 && Puzzle.pieces[w][h + 1].getNorth() == 1) {
                        value++;
                    }
                }

                // Compares right
                if (w != Puzzle.width - 1) {
                    if (Puzzle.pieces[w][h].getEast() == 1 && Puzzle.pieces[w + 1][h].getWest() == 1) {
                        value++;
                    }
                }
            }
        }
        return value;
    }

    public static int QuickSweep(int w, int h) {
        int value = 0;

        // Compares bottom
        if (h != Puzzle.height - 1) {
            if (Puzzle.pieces[w][h].getSouth() == 1 && Puzzle.pieces[w][h + 1].getNorth() == 1) {
                value++;
            }
        }

        // Compares right
        if (w != Puzzle.width - 1) {
            if (Puzzle.pieces[w][h].getEast() == 1 && Puzzle.pieces[w + 1][h].getWest() == 1) {
                value++;
            }
        }

        // Compares left
        if (w != 0) {
            if (Puzzle.pieces[w][h].getWest() == 1 && Puzzle.pieces[w - 1][h].getEast() == 1) {
                value++;
            }
        }

        // Compares top
        if (h != 0) {
            if (Puzzle.pieces[w][h].getNorth() == 1 && Puzzle.pieces[w][h - 1].getSouth() == 1) {
                value++;
            }
        }

        return value;
    }

    public void createCompleteSubScene() {
        complete = new CompleteSubScene();
        gamePane.getChildren().add(complete);
        complete.moveSubScene();
    }

    public void createNextLvlSubScene() {
        next = new NextLvlSubScene();
        gamePane.getChildren().add(next);
        next.moveSubScene();
        next.getPane().getChildren().add(createNextButton());
    }

    private void createPauseSubScene() {
        pause = new PauseSubScene();
        gamePane.getChildren().add(pause);
        pause.getPane().getChildren().addAll(createBacktoMainMenuButton(), createResumeButton());
    }

    private void createPauseButton() {
        PButton pauseBtn = new PButton("PAUSE");
        pauseBtn.setLayoutX(GAME_WIDTH * 0.5);
        pauseBtn.setLayoutY(GAME_HEIGHT + 150);
        gamePane.getChildren().add(pauseBtn);

        pauseBtn.setOnMouseClicked(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent mouseEvent) {
                pause.moveSubScene();
            }
        });
    }

    private PButton createResumeButton() {
        PButton resumeBtn = new PButton("RESUME");
        resumeBtn.setLayoutX(GAME_WIDTH * 0.5);
        resumeBtn.setLayoutY(GAME_HEIGHT + 100);
        resumeBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: white");
        resumeBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                pause.moveSubScene();
            }
        });
        return resumeBtn;
    }

    private PButton createBacktoMainMenuButton() {
        PButton bcktoMainMenuBtn = new PButton("MAIN MENU");
        bcktoMainMenuBtn.setLayoutX(GAME_WIDTH * 0.5);
        bcktoMainMenuBtn.setLayoutY(GAME_HEIGHT + 150);
        bcktoMainMenuBtn.setStyle("-fx-background-color: black; -fx-text-fill: white");
        bcktoMainMenuBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                addScore();
                MainMenuController main_menu = new MainMenuController();
                main_menu.getMainStage().show();
                gameStage.hide();
            }
        });
        return bcktoMainMenuBtn;
    }

    private PButton createNextButton() {
        PButton nextBtn = new PButton("NEXT");
        nextBtn.setLayoutX(GAME_WIDTH * 0.5);
        nextBtn.setLayoutY(GAME_HEIGHT + 50);
        nextBtn.setStyle("-fx-background-color: black; -fx-text-fill: white");
        nextBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                LevelController level = new LevelController();
                level.createNewLevel(gameStage);
            }
        });
        return nextBtn;
    }

    private void createBackground() {
        Image backgroundImage = null;
        try {
            backgroundImage = new Image(new FileInputStream("src/main/resources/com/juan/img/background.png"), 256,256,false,true);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        BackgroundImage background = new BackgroundImage(backgroundImage, BackgroundRepeat.REPEAT, BackgroundRepeat.REPEAT, BackgroundPosition.DEFAULT, null);
        gamePane.setBackground(new Background(background));
    }

    private void addScore() {
        try {
            db.connect();

            String date = String.valueOf(java.time.LocalDate.now());
            Instant end = Instant.now();
            Duration timeElapsed = Duration.between(start, end);
            int time = (int) timeElapsed.toSeconds();
            int score = numLevel;

            String sql = "INSERT INTO score VALUES ('" + id + "','" + date + "', '" + time + "', '" + score + "')";
            Database.stmt.executeUpdate(sql);
            Database.stmt.close();
            Database.conn.close();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

}