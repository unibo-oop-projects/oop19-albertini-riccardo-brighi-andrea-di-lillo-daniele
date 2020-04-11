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
import javafx.scene.control.Label;
import javafx.scene.effect.Glow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.util.Duration;
import model.player.PlayersCollection;
import model.player.PlayersCollectionImpl;
import utility.ImageEffects;

import java.io.IOException;
import java.net.URL;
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
    public ImageView imgLogin;

    @FXML
    public HBox hbLogin;

    @FXML
    public ImageView btnAddBall;

    @FXML
    public AnchorPane Anchor;
    //TODO only for testing
    private int score = 10;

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
    public void imgLogin_onClick() throws IOException{

        FXMLLoader loader = new FXMLLoader(getClass().getResource("./../layouts/playerInsertionPage.fxml"));
        Parent pane1 = (Parent)loader.load();
        Scene tableViewpParent = new Scene(pane1);
        PlayerInsertionPage controller = loader.<PlayerInsertionPage>getController();
        controller.setGameOverPageCaller(this.score, this);
        System.out.println(controller);

        Stage window =(Stage)MainPageContent.getScene().getWindow();
        window.setScene(tableViewpParent);
        window.show();
        System.out.println("Page cambiata");
    }

    @FXML
    public void btnHome_onClick() throws IOException {
        Parent wheelViewParent = FXMLLoader.load(getClass().getResource("./../layouts/main.fxml"));
        Scene wheelViewScene = new Scene(wheelViewParent);
        Stage window =(Stage)imgLogin.getScene().getWindow();
        window.setScene(wheelViewScene);
        window.show();
        System.out.println("Page cambiata");
    }

    @FXML
    public void getBack() throws  IOException {

    }

    public void setPlayerScore(int score) throws IOException {
        this.score = 40;
        if(PlayersCollectionImpl.getLeaderboard().getCurrentPlayer().isPresent()){
            PlayersCollectionImpl.getLeaderboard().getCurrentPlayer().get().setNewScore(score);
        }
        lblPunteggio.setText(""+this.score);
    }

    @FXML
    public void newColor() throws IOException {
        /*
        Parent wheelViewParent = FXMLLoader.load(getClass().getResource("./../layouts/fortuneWheelPage.fxml"));
        Scene wheelViewScene = new Scene(wheelViewParent);
        Stage window =(Stage)imgLogin.getScene().getWindow();
        window.setScene(wheelViewScene);
        window.show();*/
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

        //list.logout();
        //list.update();

        btnAddBall.setOnMouseEntered(ImageEffects.imgMouseOver);
        btnAddBall.setOnMouseExited(ImageEffects.imgMouseExit);
        restartButtonnn.setOnMouseEntered(ImageEffects.imgMouseOver);
        restartButtonnn.setOnMouseExited(ImageEffects.imgMouseExit);
        stats.setOnMouseEntered(ImageEffects.imgMouseOver);
        stats.setOnMouseExited(ImageEffects.imgMouseExit);
        btnHome.setOnMouseEntered(ImageEffects.imgMouseOver);
        btnHome.setOnMouseExited(ImageEffects.imgMouseExit);
        imgLogin.setOnMouseEntered(ImageEffects.imgMouseOver);
        imgLogin.setOnMouseExited(ImageEffects.imgMouseExit);
        try {
            //TODO problema logout
            PlayersCollectionImpl.getLeaderboard().logout();
            PlayersCollectionImpl.getLeaderboard().update();
            if(PlayersCollectionImpl.getLeaderboard().getCurrentPlayer().isEmpty())
                hbLogin.setVisible(true);
            //else
                //hbLogin.setVisible(false);
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("FFF");
        }

        System.out.println(this.score);
    }
}
