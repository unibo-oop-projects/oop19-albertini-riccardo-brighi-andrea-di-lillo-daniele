package controller;

import javafx.animation.Animation;
import javafx.animation.PathTransition;
import javafx.animation.RotateTransition;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.effect.Glow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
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
        Pane pane1 = (Pane)loader.load();
        PlayerInsertionPage controller = loader.<PlayerInsertionPage>getController();

        System.out.println(controller);


        MainPageContent.getChildren().setAll(pane1);
        controller.setGameOverPageCaller(this.score);

        System.out.println("fatto");
    }

    @FXML
    public void btnHome_onClick() throws IOException {
        Pane pane = FXMLLoader.load(ClassLoader.getSystemResource("layouts/main.fxml"));
        MainPageContent.getChildren().setAll(pane);
    }

    @FXML
    public void getBack() throws  IOException {

    }

    @FXML
    public void mouseOver() {
        restartButtonnn.setImage(new Image("images/play-again_mouseOver.png"));
    }

    @FXML
    public void mouseExit() {
        restartButtonnn.setImage(new Image("images/play-again.png"));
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

    public void setPlayerScore(int score) throws IOException {
        this.score = score;
        if(PlayersCollectionImpl.getLeaderboard().getCurrentPlayer().isPresent()){
            PlayersCollectionImpl.getLeaderboard().getCurrentPlayer().get().setNewScore(score);
        }
        lblPunteggio.setText(""+this.score);
    }



    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        //TODO togliere logout e update

        RotateTransition rotateTransition = new RotateTransition(Duration.seconds(1), this.btnAddBall);
        rotateTransition.setFromAngle(-10);
        rotateTransition.setToAngle(10);
        rotateTransition.setAutoReverse(true);
        rotateTransition.setCycleCount(PathTransition.INDEFINITE);

        if(rotateTransition.getStatus() == Animation.Status.RUNNING)
            rotateTransition.pause();
        else
            rotateTransition.play();

        //list.logout();
        //list.update();

        btnAddBall.setOnMouseEntered(ImageEffects.imgMouseOver);
        btnAddBall.setOnMouseExited(eventHandlerExit);
        restartButtonnn.setOnMouseEntered(ImageEffects.imgMouseOver);
        restartButtonnn.setOnMouseExited(eventHandlerExit);
        stats.setOnMouseEntered(eventHandlerOver);
        stats.setOnMouseExited(eventHandlerExit);
        btnHome.setOnMouseEntered(eventHandlerOver);
        btnHome.setOnMouseExited(eventHandlerExit);
        imgLogin.setOnMouseEntered(eventHandlerOver);
        imgLogin.setOnMouseExited(eventHandlerExit);
        try {
            if(PlayersCollectionImpl.getLeaderboard().getCurrentPlayer().isEmpty())
                hbLogin.setVisible(true);
            else
                hbLogin.setVisible(false);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
