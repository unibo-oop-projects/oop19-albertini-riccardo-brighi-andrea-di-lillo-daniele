package controller;

import javafx.animation.Animation;
import javafx.animation.PathTransition;
import javafx.animation.RotateTransition;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.util.Pair;
import model.player.PlayersCollection;
import model.player.PlayersCollectionImpl;
import utility.BallColor;

import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

public class FortuneWheelController implements Initializable {

    @FXML
    ImageView imgWheel;

    @FXML
    Label lblColor;

    @FXML
    Pane MainPageContent;

    @FXML
    Label lblUpState;

    private PlayersCollection listPlayers;

    @FXML
    void rotate() throws InterruptedException, IOException {
        int casuale = (int)(Math.random()*12);
        System.out.println(casuale);
        BallColor color = BallColor.getColorByIndex(casuale);
        String name = color.getName();
        int degree = color.getDegreeValue();
        System.out.println(BallColor.getColorByIndex(casuale));
        //TODO scrivere risultato dopo che la ruota ha finito di girare
        RotateTransition rotateTransition = new RotateTransition(Duration.seconds(3), this.imgWheel);
        rotateTransition.setFromAngle(0);
        rotateTransition.setToAngle(720+degree-90);
        rotateTransition.setAutoReverse(false);
        rotateTransition.setCycleCount(1);

        if(rotateTransition.getStatus() == Animation.Status.RUNNING){
            rotateTransition.pause();
        } else {
            rotateTransition.play();
        }

        var ev = rotateTransition.onFinishedProperty();

        ev.setValue(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                lblColor.setText("Colore: "+ name);
                try {
                    listPlayers = PlayersCollectionImpl.getLeaderboard();
                    listPlayers.getCurrentPlayer().get().addNewColor(color);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    @FXML
    public void getBack() throws IOException {
        /*Parent wheelViewParent = FXMLLoader.load(getClass().getResource("./../layouts/endGamePage.fxml"));
        Scene wheelViewScene = new Scene(wheelViewParent);
        Stage window =(Stage)imgWheel.getScene().getWindow();
        window.setScene(wheelViewScene);
        window.show();*/
        Pane pane = FXMLLoader.load(ClassLoader.getSystemResource("layouts/endGamePage.fxml"));
        MainPageContent.getChildren().setAll(pane);
        System.out.println("Page cambiata");
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        lblUpState.setText("Gira la ruota della fortuna");
        try {
            listPlayers = PlayersCollectionImpl.getLeaderboard();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
