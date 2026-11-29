package com.juan;

import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.effect.Glow;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.text.Font;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class PButton extends Button {
    
    private final String FONT_PATH = "src/main/resources/com/juan/fonts/Minecraft.ttf";
    private final String BUTTON_PRESSED_STYLE = "-fx-background-color: transparent; -fx-text-fill: white";
    private final String BUTTON_FREE_STYLE = "-fx-background-color: transparent; -fx-text-fill: #acacac";

    public PButton(String text) {
        setText(text);
        setButtonFont();
        setPrefWidth(200);
        setPrefHeight(50);
        setStyle(BUTTON_FREE_STYLE);
        initButtonListeners();
    }

    private void setButtonFont() {
        try {
            setFont(Font.loadFont(new FileInputStream(FONT_PATH),20));
        } catch (FileNotFoundException e) {
            setFont(Font.font("Verdana", 20));
        }
    }

    private void setButtonPressedStyle() {
        setStyle(BUTTON_PRESSED_STYLE);
    }

    private void setButtonReleasedStyle() {
        setStyle(BUTTON_FREE_STYLE);
    }

    private void initButtonListeners() {

        setOnMousePressed(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent mouseEvent) {
                if (mouseEvent.getButton().equals(MouseButton.PRIMARY)) {
                    setButtonPressedStyle();
                }
            }
        });

        setOnMouseReleased(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent mouseEvent) {
                if (mouseEvent.getButton().equals(MouseButton.PRIMARY)) {
                    setButtonReleasedStyle();
                }
            }
        });

        setOnMouseEntered(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent mouseEvent) {
                setEffect(new Glow());
            }
        });

        setOnMouseExited(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent mouseEvent) {
                setEffect(null);
            }
        });

    }

}
