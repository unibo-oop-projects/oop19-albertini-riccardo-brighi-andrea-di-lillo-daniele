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
import utility.BallColor;

import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

public class FortuneWheelController implements Initializable {

    enum Color{
        ROSSO,
        BLU,
        AZZURRO,
        VERDE,
        VERDE_CHIARO,
        VERDE_ACQUA,
        VIOLA_SCURO,
        VIOLA,
        VIOLETTO,
        FUCSIA,
        GIALLO,
        ARANCIONE
    }

    Map<Integer, Pair<Color, Integer>> colors;

    @FXML
    ImageView imgWheel;

    @FXML
    Label lblColor;

    @FXML
    Pane MainPageContent;

    @FXML
    void rotate() throws InterruptedException {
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

        if(rotateTransition.getStatus() == Animation.Status.RUNNING)
            rotateTransition.pause();
        else
            rotateTransition.play();
        var ev = rotateTransition.onFinishedProperty();
        ev.setValue(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                lblColor.setText("Colore: "+ name);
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
        this.colors = new HashMap<>();
        this.colors.put(0, new Pair<>(Color.VERDE_CHIARO, 80));
        this.colors.put(1, new Pair<>(Color.VERDE, 45));
        this.colors.put(2, new Pair<>(Color.VERDE_ACQUA, 15));
        this.colors.put(3, new Pair<>(Color.AZZURRO, 15));
        this.colors.put(4, new Pair<>(Color.BLU, 315));
        this.colors.put(5, new Pair<>(Color.VIOLA_SCURO, 285));
        this.colors.put(6, new Pair<>(Color.VIOLA, 255));
        this.colors.put(7, new Pair<>(Color.VIOLETTO, 220));
        this.colors.put(8, new Pair<>(Color.FUCSIA, 195));
        this.colors.put(9, new Pair<>(Color.GIALLO, 105));
        this.colors.put(10, new Pair<>(Color.ARANCIONE, 135));
        this.colors.put(11, new Pair<>(Color.ROSSO, 165));
    }
}
