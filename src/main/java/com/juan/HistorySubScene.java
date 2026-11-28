package com.juan;

import javafx.animation.TranslateTransition;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.SubScene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.util.Duration;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.sql.SQLException;
import java.sql.*;
import java.util.ArrayList;

public class HistorySubScene extends SubScene {
    
    private final static String FONT_PATH = "src/main/resources/com/juan/fonts/Minecraft.ttf";
    private final static String BACKGROUND_IMAGE = "src/main/resources/com/juan/img/brown_pressed.png";

    Database db = new Database();
    private TableView<History> tableView = new TableView<>();
    private boolean isHidden;

    public HistorySubScene() throws SQLException, ClassNotFoundException {
        super(new AnchorPane(), 400, 400);
        prefWidth(400);
        prefHeight(400);

        BackgroundImage image = null;
        try {
            image = new BackgroundImage(new Image(new FileInputStream(BACKGROUND_IMAGE), 400, 400, false, true),
                    BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, null);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        AnchorPane root2 = (AnchorPane) this.getRoot();

        buildData();

        tableView.setPrefWidth(300);
        tableView.setPrefHeight(250);
        tableView.setLayoutX(50);
        tableView.setLayoutY(100);

        File fontFile = new File(FONT_PATH); // Replace with your font file path
        Font customFont = Font.loadFont(fontFile.toURI().toString(), 30); // Adjust the font size as needed
        tableView.setStyle("-fx-background-color: transparent; -fx-font-size: 17; -fx-text-alignment: center; -fx-font-family: '" + customFont.getFamily() + "';");

        Label label = new Label("HISTORY");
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

        root2.setBackground(new Background(image));
        root2.getChildren().addAll(label, tableView);

        setLayoutX(500);
        setLayoutY(150);
    }

    public void buildData() throws ClassNotFoundException, SQLException {
        String DB_URL = "jdbc:mysql://localhost:3306/gamedb";
        String DB_USER = "root";
        String DB_PASS = "";
        String select = "SELECT * FROM score";

        Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        ResultSet resultSet = null;
        try {
            PreparedStatement preparedStatement = conn.prepareStatement(select);
            resultSet = preparedStatement.executeQuery();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        ObservableList dbData = FXCollections.observableArrayList(dataBaseArrayList(resultSet));

        //Giving readable names to columns
        for(int i=1 ; i<resultSet.getMetaData().getColumnCount(); i++) {
            TableColumn column = new TableColumn<>();
            switch (resultSet.getMetaData().getColumnName(i+1)) {
                case "date":
                    column.setText("DATE");
                    break;
                case "time":
                    column.setText("TIME");
                    break;
                case "score":
                    column.setText("SCORE");
                    break;
                default: column.setText(resultSet.getMetaData().getColumnName(i+1)); //if column name in SQL Database is not found, then TableView column receive SQL Database current column name (not readable)
                    break;
            }
            column.setCellValueFactory(new PropertyValueFactory<>(resultSet.getMetaData().getColumnName(i+1))); //Setting cell property value to correct variable from Person class.
            column.setPrefWidth(100);
            tableView.getColumns().add(column);
        }

        //Filling up tableView with data
        tableView.setItems(dbData);

    }

    /*public void updateTable() {
        try {
            db.connect();
            String sql = "SELECT * FROM history";
            Database.rs = Database.stmt.executeQuery(sql);
            DefaultListModel<String> listModel = new DefaultListModel<>();
            while (JDBC.rs.next()) {
                listModel.addElement(JDBC.rs.getString("name"));
            }
            jList1.setModel(listModel);
            JDBC.rs.close();
            JDBC.stmt.close();
            JDBC.conn.close();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }*/

    public class History {

        StringProperty date = new SimpleStringProperty(); //variable names should be exactly as column names in SQL Database Table. In case if you want to use <int> type instead of <IntegerProperty>, then you need to use getter/setter procedures instead of xxxProperty() below
        IntegerProperty time = new SimpleIntegerProperty();
        IntegerProperty score = new SimpleIntegerProperty();

        public StringProperty dateProperty() { //name should be exactly like this [IntegerProperty variable name (id) + (Property) = idProperty] (case sensitive)
            return date;
        }

        public IntegerProperty timeProperty() {
            return time;
        }

        public IntegerProperty scoreProperty() {
            return score;
        }

        public History(String dateValue, int timeValue, int scoreValue) {
            date.set(dateValue);
            time.set(timeValue);
            score.set(scoreValue);
        }

        History(){}
    }

    private ArrayList dataBaseArrayList(ResultSet resultSet) throws SQLException {
        ArrayList<History> data =  new ArrayList<>();
        while (resultSet.next()) {
            History score = new History();
            score.date.set(resultSet.getString("date"));
            score.time.set(resultSet.getInt("time"));
            score.score.set(resultSet.getInt("score"));
            data.add(score);
        }
        return data;
    }

    public void moveSubScene() {
        TranslateTransition transition = new TranslateTransition();
        transition.setDuration(Duration.seconds(0.3));
        transition.setNode(this);

        if (isHidden) {
            transition.setToX(-450);
            isHidden = false;
            //updateTable();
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
