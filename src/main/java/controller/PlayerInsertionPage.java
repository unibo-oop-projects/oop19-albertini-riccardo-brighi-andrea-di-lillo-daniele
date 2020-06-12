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
    private ImageView imgPlay;

    @FXML
    private Label lblControl;

    @FXML
    private TextField txtTextBox;

    @FXML
    private Pane MainPageContent;

    @FXML
    private Label lblCurrentPlayer;

    @FXML
    public void btnSelect_onClick() throws IOException, ParseException {
        String name = txtTextBox.getText();
        if(name.isEmpty())
            return;
        int present = 0;
        PlayersCollection leaderboard = PlayersCollectionImpl.getCollectionFromDisk();
        for(Player p:leaderboard.getPlayers().get()){
            if(p.getName().equals(name)){
                present = 1;
            }
        }
        if(present == 1) {
            leaderboard.setCurrentPlayer(name);
            lblControl.setText("Bentornato "+name);
        } else {
            System.out.println("Assente");
            leaderboard.addPlayer(name);
            leaderboard.setCurrentPlayer(name);
            lblControl.setText("Hai creato il tuo profilo");
        }
        lblCurrentPlayer.setText(name);
        leaderboard.update();
    }

    @FXML
    public void btnGetBack_onClick() throws IOException {
        Pane pane = FXMLLoader.load(ClassLoader.getSystemResource("layouts/main.fxml"));
        MainPageContent.getChildren().setAll(pane);
    }

    @FXML
    public void bel() throws IOException {
        Parent startGameParent = FXMLLoader.load(ClassLoader.getSystemResource("layouts/playerView.fxml"));
        Scene gameScene = new Scene(startGameParent);
        Stage window =(Stage)this.MainPageContent.getScene().getWindow();
        window.setScene(gameScene);
        window.show();
    }


    public void imgPlay_onClick() throws IOException, ParseException {
        if(PlayersCollectionImpl.getCollectionFromDisk().getCurrentPlayer().isEmpty()){
            lblControl.setText("Non sei loggato");
            return;
        }
        Parent startGameParent = FXMLLoader.load(ClassLoader.getSystemResource("layouts/gamePage.fxml"));
        Scene gameScene = new Scene(startGameParent);
        Stage window =(Stage)this.MainPageContent.getScene().getWindow();
        window.setScene(gameScene);
        window.show();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        PlayersCollection leaderboard = null;
        try {
            leaderboard = PlayersCollectionImpl.getCollectionFromDisk();
            if(leaderboard.getCurrentPlayer().isPresent())
                lblCurrentPlayer.setText(leaderboard.getCurrentPlayer().get().getName());
            else
                lblCurrentPlayer.setText("");
        } catch (IOException | ParseException e) {
            e.printStackTrace();
        }

        lblControl.setText("");
        imgPlay.setOnMouseExited(ImageEffects.imgMouseExit);
        imgPlay.setOnMouseEntered(ImageEffects.imgMouseOver);
    }
}
