package controllers;


import Model.Player.PlayerImpl;
import Model.Player.PlayersCollectionImpl;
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
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;

import java.awt.event.ActionListener;
import java.io.*;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class LBController implements Initializable{

    private String path = "./";

    @FXML
    public ImageView restartButton;

    @FXML
    public BorderPane leaderPane;

    @FXML
    public Pane MainPageContent;

    int paginaChiamante = 0;

    public LBController(){}
    public LBController(int data){
        this.paginaChiamante = data;
    }

    @FXML
    public void onClick() throws IOException {
        System.out.println("CIAOOOOO");
        if(paginaChiamante == 1) {
            Pane pane = FXMLLoader.load(ClassLoader.getSystemResource("layouts/endGamePage.fxml"));
            MainPageContent.getChildren().setAll(pane);
        } else {
            Pane pane = FXMLLoader.load(ClassLoader.getSystemResource("layouts/main.fxml"));
            MainPageContent.getChildren().setAll(pane);
        }


    }

    public void init(int data){
        this.paginaChiamante = data;
        System.out.println("Data="+this.paginaChiamante);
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
        System.out.println("Data="+paginaChiamante);
        restartButton.setOnMouseEntered(eventHandlerOver);
        restartButton.setOnMouseExited(eventHandlerExit);

        try {
            caricaDati("");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void caricaDati(String path) throws Exception{
        //fare una classe di testing per la serializzazione e utilizzo di PlayersCollection
        PlayerImpl p1 = new PlayerImpl("Daniele", 1);
        PlayerImpl p2 = new PlayerImpl("Riccardo",2);
        PlayerImpl p3 = new PlayerImpl("Giancluca",3);
        PlayerImpl p4 = new PlayerImpl("Alex",4);
        PlayersCollectionImpl list = new PlayersCollectionImpl();
        list.addPlayer(p1);
        list.addPlayer(p2);
        list.addPlayer(p3);
        list.addPlayer(p4);

        try(final ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("./fileLeaderboard.ser"))){
            out.writeObject(list);
        }
        catch (Exception e){
            System.out.println("ERRORE");
        }

        try(final ObjectInputStream in = new ObjectInputStream(new FileInputStream("./fileLeaderboard.ser"))){
            System.out.println((PlayersCollectionImpl)in.readObject());
        }
        VBox boxLeft = new VBox();
        Label label1 = new Label("CIAO");
        label1.getStyleClass().add("scrollpane-text");
        boxLeft.getChildren().add(label1);
        leaderPane.setLeft(boxLeft);

        VBox boxRight = new VBox();
        Label label2 = new Label("50");
        label2.getStyleClass().add("scrollpane-text");
        boxRight.getChildren().add(label2);
        leaderPane.setRight(boxRight);
    }
}
