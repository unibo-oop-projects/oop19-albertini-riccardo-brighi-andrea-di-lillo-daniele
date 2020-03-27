package controllers;

import Model.Player.Player;
import Model.Player.PlayersCollection;
import Model.Player.PlayersCollectionImpl;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.effect.Glow;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.URL;
import java.util.ResourceBundle;

public class PlayerInsertionPage implements Initializable {

    @FXML
    private Button btnGetBack;

    @FXML
    private Button btnSelect;

    @FXML
    private ImageView imgPlay;

    @FXML
    private Label lblControl;

    @FXML
    private TextField txtTextBox;

    @FXML
    private BorderPane mainPageContent;

    private int paginaChiamante = 0;

    public PlayerInsertionPage(){}
    public PlayerInsertionPage(int data){
        this.paginaChiamante = data;
    }

    @FXML
    public void btnSelect_onClick() {
        String name = txtTextBox.getText();
        int presente = 0;
        //lettura file di dati sui Player

        PlayersCollectionImpl leaderboard = PlayersCollectionImpl.getLeaderboardInformation().get();
        for(Player p:leaderboard.getPlayers()){
            if(p.getName().equals(name)){
                presente = 1;
            }
        }
        if(presente == 1)
            System.out.println("Presente");
        else
            System.out.println("Assente");
    }

    @FXML
    public void  btnGetBack_onClick() throws IOException {
        if(paginaChiamante == 0) {
            Pane pane = FXMLLoader.load(ClassLoader.getSystemResource("layouts/main.fxml"));
            mainPageContent.getChildren().setAll(pane);
        } else {
            Pane pane = FXMLLoader.load(ClassLoader.getSystemResource("layouts/endGamePage.fxml"));
            mainPageContent.getChildren().setAll(pane);
        }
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

    public void imgPlay_onClick(){
        //TODO
    }

    public void setGameOverPageCaller(){
        paginaChiamante = 1;
        System.out.println("Gameover called");
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        imgPlay.setOnMouseExited(eventHandlerExit);
        imgPlay.setOnMouseEntered(eventHandlerOver);
    }
}
