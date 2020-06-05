package controller;

import model.player.Player;
import model.player.PlayersCollection;
import model.player.PlayersCollectionImpl;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import org.tinylog.Logger;
import utility.ImageEffects;

import java.io.*;
import java.net.URL;
import java.util.ResourceBundle;

public class LBController implements Initializable{

    @FXML
    public ImageView restartButton;

    @FXML
    public BorderPane leaderPane;

    @FXML
    public Pane MainPageContent;

    private int paginaChiamante = 0;

    @FXML
    public void getBack() throws IOException {
        if(paginaChiamante == 1) {
            Pane pane = FXMLLoader.load(ClassLoader.getSystemResource("layouts/endGamePage.fxml"));
            MainPageContent.getChildren().setAll(pane);
        } else {
            Pane pane = FXMLLoader.load(ClassLoader.getSystemResource("layouts/main.fxml"));
            MainPageContent.getChildren().setAll(pane);
        }
        Logger.info("PAGE CHANGING: Changed to previous page from game over page");
    }

    public void init(int data){
        this.paginaChiamante = data;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        restartButton.setOnMouseEntered(ImageEffects.imgMouseOver);
        restartButton.setOnMouseExited(ImageEffects.imgMouseExit);
        Logger.info("LOADING LEADERBOARD DATA...");
        try {
            caricaDati("");
            Logger.info("LOADED LEADERBOARD DATA SUCCESFULLY");
        } catch (Exception e) {
            Logger.error("ERROR WHILE LOADING LEADERBOARD DATA IN LEADERBOARD PAGE");
        }
    }

    private void caricaDati(String path) throws Exception{
        int cont = 1;
        String styleClass = "";
        VBox boxLeft = new VBox();
        VBox boxRight = new VBox();
        PlayersCollection list = PlayersCollectionImpl.getLeaderboard();
        System.out.println(list.toString());
        if(list.getPlayersInOrder().isEmpty())
            return;
        for(Player p : list.getPlayersInOrder().get()){
            styleClass = "";
            if(cont == 1)
                styleClass = "gold_text";
            else
                if(cont == 2)
                    styleClass = "silver_text";
                else
                    if(cont == 3)
                        styleClass = "bronze_text";

            Label label1 = new Label(p.getName());
            label1.getStyleClass().add("scrollpane-text");
            label1.getStyleClass().add(styleClass);
            boxLeft.getChildren().add(label1);
            leaderPane.setLeft(boxLeft);

            Label label2 = new Label(""+p.getBestScore());
            label2.getStyleClass().add("scrollpane-text");
            label2.getStyleClass().add(styleClass);
            boxRight.getChildren().add(label2);
            leaderPane.setRight(boxRight);
            cont ++;
        }
    }
}
