package controllers;


import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.Effect;
import javafx.scene.effect.Glow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;

import java.awt.event.ActionListener;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class LBController implements Initializable{

    @FXML
    public ImageView restartButton;

    @FXML
    public Pane MainPageContent;

    @FXML
    public void onClick() throws IOException {
        System.out.println("CIAOOOOO");
        Pane pane = FXMLLoader.load(ClassLoader.getSystemResource("layouts/endGamePage.fxml"));
        MainPageContent.getChildren().setAll(pane);

    }


    EventHandler<MouseEvent> eventHandlerOver = mouseEvent -> {
        ImageView img = (ImageView)mouseEvent.getSource();
        Glow glow = new Glow(0.2);
        img.setEffect(glow);
    };

    EventHandler<MouseEvent> eventHandlerExit = mouseEvent -> {
        ImageView img = (ImageView)mouseEvent.getSource();
        Glow glow = new Glow(0.0);
        img.setEffect(glow);
    };

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        restartButton.setOnMouseEntered(eventHandlerOver);
        restartButton.setOnMouseExited(eventHandlerExit);
    }

}
