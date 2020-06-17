package controller;

import javafx.animation.*;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.util.Duration;
import model.player.Player;
import model.player.PlayersCollection;
import model.player.PlayersCollectionImpl;
import org.json.simple.parser.ParseException;
import org.tinylog.Logger;
import utility.ImageEffects;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public final class FinalPageController implements Initializable {

    @FXML
    private ImageView restartButtonnn;

    @FXML
    private ImageView stats;

    @FXML
    private ImageView btnHome;

    @FXML
    private Pane MainPageContent;

    @FXML
    private Label lblMonete;

    @FXML
    private Label lblMonetineAggiuntive;

    @FXML
    private Label lblPunteggio;

    @FXML
    private Label lblStateMessage;

    @FXML
    private ImageView btnAddBall;

    @FXML
    private Label lblBestScore;

    private PlayersCollection listPlayers;

    @FXML
    public void openLeaderboard() throws IOException {
        FXMLLoader loader = new FXMLLoader(ClassLoader.getSystemResource("layouts/leaderboard.fxml"));
        Pane pane = loader.load();
        LBController controller = loader.getController();

        MainPageContent.getChildren().setAll(pane);
        controller.init(1);

        Logger.info("PAGE CHANGING: Changed to leaderboard page from game over page");
    }

    @FXML
    public void btnHome_onClick() throws IOException {
        Parent wheelViewParent = FXMLLoader.load(ClassLoader.getSystemResource("layouts/main.fxml"));
        Scene wheelViewScene = new Scene(wheelViewParent);
        Stage window =(Stage)this.MainPageContent.getScene().getWindow();
        window.setScene(wheelViewScene);
        window.show();
        Logger.info("PAGE CHANGING: Changed to home page from game over page");
    }

    @FXML
    public void replay() throws  IOException {
        Parent gameParent = FXMLLoader.load(ClassLoader.getSystemResource("layouts/gamePage.fxml"));
        Scene gameScene = new Scene(gameParent);
        Stage window =(Stage) this.MainPageContent.getScene().getWindow();
        window.setScene(gameScene);
        window.show();
        Logger.info("PAGE CHANGING: Changed to new game page from game over page");
    }

    public void setPlayerScore(int score, int money) throws IOException {

        if (listPlayers.getCurrentPlayer().isPresent()) {
            Player currentPlayer = this.listPlayers.getCurrentPlayer().get();
            currentPlayer.setNewScore(score);
            currentPlayer.addMoney(money);
            listPlayers.update();
            lblPunteggio.setText("" + currentPlayer.getLastScore());
            lblBestScore.setText("" + currentPlayer.getBestScore());
            lblMonete.setText("" + currentPlayer.getCurrentMoney());
            lblMonetineAggiuntive.setText("+" + money);
        } else {
            throw new IllegalStateException();
        }
    }

    @FXML
    public void newColor() throws IOException {
        if (listPlayers.getCurrentPlayer().get().getCurrentMoney() < 1) {
            lblStateMessage.setText("Hai bisogno di almeno 1 monete");
            return;
        }
        Pane pane = FXMLLoader.load(ClassLoader.getSystemResource("layouts/fortuneWheelPage.fxml"));
        MainPageContent.getChildren().setAll(pane);
        Logger.info("PAGE CHANGING: Changed to fortune wheel page from game over page");
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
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
            listPlayers = PlayersCollectionImpl.getCollectionFromDisk();
            if (listPlayers.getCurrentPlayer().isEmpty()) {
                throw new IllegalStateException();
            } else {
                lblPunteggio.setText(""+listPlayers.getCurrentPlayer().get().getLastScore());
                lblBestScore.setText(""+listPlayers.getCurrentPlayer().get().getBestScore());
                lblMonete.setText("" + listPlayers.getCurrentPlayer().get().getCurrentMoney());
            }
        } catch (IOException | ParseException e) {
            e.printStackTrace();
        }
    }
}
