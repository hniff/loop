package com.juan;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.fxml.FXML;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import static com.juan.Piece.numLevel;

public class MainMenuController {

    private AnchorPane mainPane;
    private Scene mainScene;
    private Stage mainStage;
    public static final int WIDTH = 500;
    public static final int HEIGHT = 700;

    private HistorySubScene history;
    private ExitSubScene exit;

    public static Instant start;
    public static int id;

    Database db = new Database();

    List<PButton> menuButtons;

    public MainMenuController() {
        try {
            db.connect();
            String sql = "SELECT id FROM score ORDER BY id DESC LIMIT 1";
            Database.rs = Database.stmt.executeQuery(sql);
            if(Database.rs.next()){
                id = Database.rs.getInt("id");
            }
            Database.stmt.close();
            Database.conn.close();
        } catch (SQLException e) {
            System.out.println(e);
        }
        menuButtons = new ArrayList<>();
        mainPane = new AnchorPane();
        mainScene = new Scene(mainPane, WIDTH, HEIGHT);
        mainStage = new Stage();
        mainStage.setScene(mainScene);
        createButtons();
        createBackground();
        createLogo();
        createHistorySubScene();
        createExitSubScene();
    }

    private void createHistorySubScene() {
        try {
            history = new HistorySubScene();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        mainPane.getChildren().add(history);

        history.getPane().getChildren().add(createCloseButton());
    }

    private void createExitSubScene() {
        exit = new ExitSubScene();
        mainPane.getChildren().add(exit);

        exit.getPane().getChildren().addAll(createYesButton(), createNoButton());
    }

    public Stage getMainStage() {
        return mainStage;
    }

    private void addMenuButton(PButton btn) {
        btn.setLayoutX(WIDTH * 0.3);
        btn.setLayoutY((HEIGHT * 0.5) + menuButtons.size() * 55);
        menuButtons.add(btn);
        mainPane.getChildren().add(btn);
    }

    private void createPlayButton() {
        PButton startBtn = new PButton("PLAY");
        addMenuButton(startBtn);

        startBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                numLevel = 0;
                id += 1;
                start = Instant.now();
                LevelController level = new LevelController();
                level.createNewLevel(mainStage);
            }
        });
    }

    private void createHistoryButton() {
        PButton hisBtn = new PButton("HISTORY");
        addMenuButton(hisBtn);

        hisBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                history.moveSubScene();
            }
        });

    }

    private void createExitButton() {
        PButton exitBtn = new PButton("EXIT");
        addMenuButton(exitBtn);

        exitBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                exit.moveSubScene();
            }
        });
    }

    private PButton createCloseButton() {
        PButton closeBtn = new PButton("X");
        closeBtn.setLayoutX(260);
        closeBtn.setLayoutY(15);
        closeBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                history.moveSubScene();
            }
        });
        return closeBtn;
    }

    private PButton createNoButton() {
        PButton noBtn = new PButton("NO");
        noBtn.setLayoutX(230);
        noBtn.setLayoutY(325);
        noBtn.setPrefWidth(100);
        noBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                exit.moveSubScene();
            }
        });
        return noBtn;
    }

    private PButton createYesButton() {
        PButton yesBtn = new PButton("YES");
        yesBtn.setLayoutX(170);
        yesBtn.setLayoutY(325);
        yesBtn.setPrefWidth(100);
        yesBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                mainStage.close();
            }
        });
        return yesBtn;
    }

    private void createButtons() {
        createPlayButton();
        createHistoryButton();
        createExitButton();
        createCloseButton();
    }

    private void createBackground() {
        Image backgroundImage = null;
        try {
            backgroundImage = new Image(new FileInputStream("src/main/resources/com/juan/img/background.png"), 256,256,false,true);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        BackgroundImage background = new BackgroundImage(backgroundImage, BackgroundRepeat.REPEAT, BackgroundRepeat.REPEAT, BackgroundPosition.DEFAULT, null);
        mainPane.setBackground(new Background(background));
    }

    private void createLogo() {
        ImageView logo = null;
        try {
            logo = new ImageView(new Image(new FileInputStream("src/main/resources/com/juan/img/4cross.png")));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        logo.setLayoutX(WIDTH * 0.4);
        logo.setLayoutY(HEIGHT * 0.2);

        mainPane.getChildren().add(logo);
    }

}
