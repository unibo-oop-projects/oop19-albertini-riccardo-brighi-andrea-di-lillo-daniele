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

    int data = 0;

    public LBController(){}
    public LBController(int data){
        this.data = data;
    }

    @FXML
    public void onClick() throws IOException {
        System.out.println("CIAOOOOO");
        if(data == 2) {
            Pane pane = FXMLLoader.load(ClassLoader.getSystemResource("layouts/main.fxml"));
            MainPageContent.getChildren().setAll(pane);
        } else {
            Pane pane = FXMLLoader.load(ClassLoader.getSystemResource("layouts/main.fxml"));
            MainPageContent.getChildren().setAll(pane);
        }


    }

    public void init(int data){
        this.data = data;
        System.out.println("Data="+this.data);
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
        System.out.println("Data="+data);
        restartButton.setOnMouseEntered(eventHandlerOver);
        restartButton.setOnMouseExited(eventHandlerExit);
    }

}
