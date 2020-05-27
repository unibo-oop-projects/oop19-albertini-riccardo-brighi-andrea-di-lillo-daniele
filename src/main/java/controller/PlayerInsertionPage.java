package controller;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import model.player.Player;
import model.player.PlayersCollection;
import model.player.PlayersCollectionImpl;
import org.json.simple.parser.ParseException;
import utility.ImageEffects;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

import java.io.IOException;
import java.net.URL;
import java.util.Random;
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
    private Pane MainPageContent;

    @FXML
    private Label lblCurrentPlayer;

    private int paginaChiamante = 0;
    private int score = 0;
    private FinalPageController fp;
    public PlayerInsertionPage(){}
    public PlayerInsertionPage(int data){
        this.paginaChiamante = data;
    }

    @FXML
    public void btnSelect_onClick() throws IOException, ParseException {
        String name = txtTextBox.getText();
        if(name.isEmpty())
            return;
        int presente = 0;
        //lettura file di dati sui Player
        Random r = new Random();
        int i = r.nextInt(3);
        PlayersCollection leaderboard = PlayersCollectionImpl.getLeaderboard();
        for(Player p:leaderboard.getPlayers().get()){
            if(p.getName().equals(name)){
                presente = 1;
            }
        }
        if(presente == 1){
            System.out.println("Presente");
            //setto il player corrente
            leaderboard.setCurrentPlayer(name);
            lblControl.setText("Bentornato "+name);
        }
        else{
            System.out.println("Assente");
            leaderboard.addPlayer(name);
            leaderboard.setCurrentPlayer(name.toUpperCase());
            lblControl.setText("Hai creato il tuo profilo");
        }
        lblCurrentPlayer.setText(name);
        if(paginaChiamante == 1){
            leaderboard.getCurrentPlayer().get().setNewScore(this.score);
        }
        leaderboard.update();
    }

    @FXML
    public void  btnGetBack_onClick() throws IOException {
        if(paginaChiamante == 0) {
            Pane pane = FXMLLoader.load(ClassLoader.getSystemResource("layouts/main.fxml"));
            MainPageContent.getChildren().setAll(pane);
        } else {
            Pane pane = FXMLLoader.load(ClassLoader.getSystemResource("layouts/endGamePage.fxml"));
            MainPageContent.getChildren().setAll(pane);
        }
    }

    @FXML
    public void logout() throws IOException, ParseException {
        PlayersCollection list = PlayersCollectionImpl.getLeaderboard();
        list.logout();
        list.update();
        this.lblControl.setText("Logged out");
    }


    public void imgPlay_onClick() throws IOException, ParseException {
        if(PlayersCollectionImpl.getLeaderboard().getCurrentPlayer().isEmpty()){
            lblControl.setText("Non sei loggato");
            return;
        }
        Parent startGameParent = FXMLLoader.load(ClassLoader.getSystemResource("layouts/gamePage.fxml"));
        Scene gameScene = new Scene(startGameParent);
        Stage window =(Stage)this.MainPageContent.getScene().getWindow();
        window.setScene(gameScene);
        window.show();
    }

    public void setGameOverPageCaller(int score, FinalPageController fp){
        this.fp = fp;
        this.paginaChiamante = 1;
        this.score = score;
        System.out.println("Gameover called");
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        PlayersCollection leaderboard = null;
        try {
            leaderboard = PlayersCollectionImpl.getLeaderboard();
            if(leaderboard.getCurrentPlayer().isPresent())
                lblCurrentPlayer.setText(leaderboard.getCurrentPlayer().get().getName());
            else
                lblCurrentPlayer.setText("");
        } catch (IOException | ParseException e) {
            e.printStackTrace();
        }

        lblControl.setText("");
        System.out.println(this.paginaChiamante);
        imgPlay.setOnMouseExited(ImageEffects.imgMouseExit);
        imgPlay.setOnMouseEntered(ImageEffects.imgMouseOver);
    }
}
