package controller;

import javafx.animation.*;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.effect.Glow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Duration;
import model.player.Player;
import model.player.PlayersCollection;
import model.player.PlayersCollectionImpl;
import utility.ImageEffects;

import java.io.IOException;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

public class FinalPageController implements Initializable {
    @FXML
    public ImageView restartButtonnn;
    @FXML
    public ImageView stats;
    @FXML
    public ImageView btnHome;

    @FXML
    public Pane MainPageContent;

    @FXML
    public Label lblPunteggio;

    @FXML
    public ImageView btnAddBall;

    @FXML
    public ImageView btnAddCoin;

    @FXML
    public Label lblBestScore;

    @FXML
    public AnchorPane Anchor;
    //TODO only for testing
    private int score = 10;

    private PlayersCollection listPlayers;
    private MouseMovement ms;

    @FXML
    public void clickHandler() throws IOException {
        System.out.println("CiAO");
        //Pane pane = FXMLLoader.load(ClassLoader.getSystemResource("layouts/leaderboard.fxml"));

        FXMLLoader loader = new FXMLLoader(getClass().getResource("./../layouts/leaderboard.fxml"));
        Pane pane1 = (Pane)loader.load();
        LBController controller = loader.<LBController>getController();

        System.out.println(controller);


        MainPageContent.getChildren().setAll(pane1);//(Pane)loader.load() pane
        controller.init(1);
    }

    @FXML
    public void btnHome_onClick() throws IOException {
        Parent wheelViewParent = FXMLLoader.load(getClass().getResource("./../layouts/main.fxml"));
        Scene wheelViewScene = new Scene(wheelViewParent);
        Stage window =(Stage)this.MainPageContent.getScene().getWindow();
        window.setScene(wheelViewScene);
        window.show();
        System.out.println("Page cambiata");
    }

    @FXML
    public void replay() throws  IOException {
        Parent gameParent = FXMLLoader.load(getClass().getResource("./../layouts/gamePage.fxml"));
        Scene gameScene = new Scene(gameParent);
        Stage window =(Stage)this.MainPageContent.getScene().getWindow();
        window.setScene(gameScene);
        window.show();
        System.out.println("Page cambiata");
    }

    public void setPlayerScore(int score) throws IOException {
        this.score = score;

        if(listPlayers.getCurrentPlayer().isPresent()){
            //TODO da testare
            // listPlayers.getCurrentPlayer().get().setNewScore(score);
            Player currentPlayer = this.listPlayers.getCurrentPlayer().get();
            currentPlayer.setNewScore(score);
            listPlayers.update();
            lblPunteggio.setText(""+currentPlayer.getLastScore());
            lblBestScore.setText(""+currentPlayer.getBestScore());
        }
    }

    @FXML
    public void newColor() throws IOException {
        /*
        Parent wheelViewParent = FXMLLoader.load(getClass().getResource("./../layouts/fortuneWheelPage.fxml"));
        Scene wheelViewScene = new Scene(wheelViewParent);
        Stage window =(Stage)imgLogin.getScene().getWindow();
        window.setScene(wheelViewScene);
        window.show();*/
        if(listPlayers.getCurrentPlayer().isEmpty() || listPlayers.getCurrentPlayer().get().getCurrentMoney() < 10){
            //return;
        }
        Pane pane = FXMLLoader.load(ClassLoader.getSystemResource("layouts/fortuneWheelPage.fxml"));
        MainPageContent.getChildren().setAll(pane);
        System.out.println("Page cambiata");
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        //TODO togliere logout e update

        RotateTransition rotateTransition = new RotateTransition(Duration.seconds(1), this.btnAddBall);
        rotateTransition.setFromAngle(-5);
        rotateTransition.setToAngle(5);
        rotateTransition.setAutoReverse(true);
        rotateTransition.setCycleCount(PathTransition.INDEFINITE);

        if(rotateTransition.getStatus() == Animation.Status.RUNNING)
            rotateTransition.pause();
        else
            rotateTransition.play();

        btnAddBall.setOnMouseEntered(ImageEffects.imgMouseOver);
        btnAddBall.setOnMouseExited(ImageEffects.imgMouseExit);
        restartButtonnn.setOnMouseEntered(ImageEffects.imgMouseOver);
        restartButtonnn.setOnMouseExited(ImageEffects.imgMouseExit);
        stats.setOnMouseEntered(ImageEffects.imgMouseOver);
        stats.setOnMouseExited(ImageEffects.imgMouseExit);
        btnHome.setOnMouseEntered(ImageEffects.imgMouseOver);
        btnHome.setOnMouseExited(ImageEffects.imgMouseExit);
        try {
            //TODO problema logout
            listPlayers = PlayersCollectionImpl.getLeaderboard();
            if(listPlayers.getCurrentPlayer().isEmpty()){
                this.btnAddBall.setImage(new Image(String.valueOf(ClassLoader.getSystemResource("images/unlockedBall.png"))));
            } else {
                lblPunteggio.setText(""+listPlayers.getCurrentPlayer().get().getLastScore());
                lblBestScore.setText(""+listPlayers.getCurrentPlayer().get().getBestScore());
                if(listPlayers.getCurrentPlayer().get().getCurrentMoney() >= 10){
                    //se ho abbastanza monetine fo qualcosa
                } else {
                    this.btnAddBall.setImage(new Image(String.valueOf(ClassLoader.getSystemResource("images/unlockedBall.png"))));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("FFF");
        }

        this.ms = new MouseMovement(this.Anchor);

    }
}
