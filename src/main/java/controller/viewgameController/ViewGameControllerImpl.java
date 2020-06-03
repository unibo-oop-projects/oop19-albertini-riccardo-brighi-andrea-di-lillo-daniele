package controller.viewgameController;

import controller.FinalPageController;
import controller.HelpController;
import controller.PauseController;
import controller.gameController.GameController;
import controller.gameController.GameControllerImpl;
import controller.mainController.MainController;
import controller.mainController.MainControllerImpl;
import controller.mouseActions.MouseMovement;
import element.Point2D;
import element.Point2DImpl;
import javafx.animation.Interpolator;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Shape;
import javafx.fxml.FXML;

import java.io.IOException;
import java.util.List;

import javafx.scene.control.Label;
import javafx.animation.*;
import javafx.scene.layout.*;
import javafx.util.*;

import java.util.*;
import java.util.stream.Collectors;

import model.block.BlockView;
import model.bonusBlock.BonusFactoryImpl;
import model.bonusBlock.BonusType;
import org.json.simple.parser.ParseException;
import view.ball.BallView;
import view.ball.BallViewFactoryCircle;
import view.bonus.BonusView;
import view.bonus.BonusViewImpl;

/**
 * The Controller related to the gamePage.fxml GUI.
 */
public final class ViewGameControllerImpl implements ViewGameController {

    @FXML
    private Pane MainPane;

    @FXML
    private BorderPane GameBorderPane;

    @FXML
    private BorderPane BlockPane;

    @FXML
    private Label lblPoint;

    @FXML
    private Label lblTopScore;

    @FXML
    private Button btnEasterEggRight;

    @FXML
    private Button btnEasterEggTop;

    @FXML
    private Button btnEasterEggLeft;

    @FXML
    private Button btnEasterEggBottom;

    /*Pause Controller*/
    private PauseController pauseController;

    /*Help Controller*/
    private HelpController helpController;

    /*Main Controller*/
    private MainController mainController;

    /*Game Controller*/
    private GameController gameController;

    private int playerBestScore = 0;

    private final double BlockPaneWidth = 350;

    private int easterEgg = 0;

    private List<Shape> myBlock = new ArrayList<>();

    public void initialize() throws IOException, ParseException {

        this.BlockPane.setPrefWidth(this.BlockPaneWidth);
        double blockPaneHeight = 600;
        this.BlockPane.setPrefHeight(blockPaneHeight);

        this.addPausePage();
        this.addHelpPage();

        /* Send main controller to Pause Controller*/
        this.mainController = new MainControllerImpl(this);
        this.gameController = new GameControllerImpl(this.mainController, this);

        Set<Point2D> firstPosition = new HashSet<>();
        firstPosition.add(this.mainController.getBallsStartPosition().isPresent() ? this.mainController.getBallsStartPosition().get() : null);
        this.drawBalls(firstPosition);

        this.playerBestScore = this.mainController.getPlayerBestScore();
        this.lblTopScore.setText(Integer.toString(this.playerBestScore));

        this.myBlock = this.gameController.newBlockLine(1);
        this.setMap();

        new MouseMovement(this.GameBorderPane, this.mainController);
    }

    public Point2D getPosition(Shape shape) {
        if (shape instanceof BlockView) {
            return new Point2DImpl(((BlockView) shape).getX(), ((BlockView) shape).getY());
        }
        else {
            return new Point2DImpl(((BonusView) shape).getPosition().getX(), ((BonusView) shape).getPosition().getY());
        }
    }

    private void addPausePage() throws IOException {
        /* Aggiungiamo pagina Pause */
        FXMLLoader loaderPause = new FXMLLoader(getClass().getResource("./../../layouts/pause.fxml"));
        Pane panePause = (Pane) loaderPause.load();
        this.pauseController = loaderPause.<PauseController>getController();
        this.pauseController.init(() -> this.mainController.restartGame());
        this.MainPane.getChildren().add(panePause);
    }

    private void addHelpPage() throws IOException {
        /* Aggiungiamo pagina Help */
        FXMLLoader loaderHelp = new FXMLLoader(getClass().getResource("./../../layouts/helpPage.fxml"));
        Pane paneHelp = (Pane) loaderHelp.load();
        this.helpController = loaderHelp.<HelpController>getController();
        this.helpController.init(false, () -> this.mainController.restartGame());
        this.MainPane.getChildren().add(paneHelp);
    }

    private void addLosePage() throws IOException {
        FXMLLoader loaderEndGame = new FXMLLoader(getClass().getResource("./../../layouts/endGamePage.fxml"));
        Parent root = loaderEndGame.load();
        //Set Y of second scene to Height of window
        root.translateYProperty().set(this.MainPane.getScene().getHeight());
        //Add second scene. Now both first and second scene is present
        this.MainPane.getChildren().add(root);

        /*FinalPage Controller*/
        FinalPageController finalPageController = loaderEndGame.<FinalPageController>getController();
        finalPageController.setPlayerScore(Integer.parseInt(this.lblPoint.getText()), this.mainController.getEarnedMoney());

        //Create new TimeLine animation
        Timeline timeline = new Timeline();
        //Animate Y property
        KeyValue kv = new KeyValue(root.translateYProperty(), 0, Interpolator.EASE_IN);
        KeyFrame kf = new KeyFrame(Duration.seconds(1.8), kv);
        timeline.getKeyFrames().add(kf);
        timeline.play();
    }

    public double getBlockPaneWidth() {
        return this.BlockPaneWidth;
    }

    public List<Shape> getMyBlock() {
        return this.myBlock;
    }

    public void drawBalls(final Set<Point2D> point2DSet) {
        Platform.runLater(() -> {
            this.BlockPane.getChildren().removeIf(i -> i instanceof BallView);
            this.BlockPane.getChildren()
                    .addAll(point2DSet.stream()
                            .map(i -> new BallViewFactoryCircle().standardBalls(i, this.mainController.getRadius(), this.mainController.getColor()))
                            .collect(Collectors.toSet()));
        });
    }

    private void setMap() {
        this.deleteAllBlocks();
        this.myBlock.forEach(i -> this.BlockPane.getChildren().add(i));
        this.myBlock.stream()
                .filter(i -> i instanceof BlockView)
                .forEach(i -> this.BlockPane.getChildren().add(((BlockView) i).getText()));
    }

    private void deleteAllBlocks() {
        this.myBlock.forEach(i -> this.BlockPane.getChildren().remove(i));
        this.myBlock.stream()
                .filter(i -> i instanceof BlockView)
                .forEach(i -> this.BlockPane.getChildren().remove(((BlockView) i).getText()));
    }

    private void updateBestScore() {
        if (Integer.parseInt(this.lblPoint.getText()) > this.playerBestScore) {
            this.lblTopScore.setText(this.lblPoint.getText());
            this.playerBestScore = Integer.parseInt(this.lblPoint.getText());
        }
    }

    private void addNewBlockLine(List<Shape> list) {
        Platform.runLater(() -> {
            for (Shape block : this.myBlock) {
                double y = this.getPosition(block).getY();
                y+= 50;
                if(block instanceof BlockView){
                    BlockView selectedBlock = (BlockView) block;
                    selectedBlock.updateBrightenColor(false);
                    selectedBlock.setY(y);
                    selectedBlock.getText().setY(y + 30);
                }else {
                    BonusView selectedBonus = (BonusView) block;
                    selectedBonus.setPosition(new Point2DImpl(selectedBonus.getPosition().getX(), y));
                }
            }

            this.myBlock.addAll(list);
            this.setMap();
            this.incrementPointLabel();
            this.removeBonus();

            if (this.gameController.checkLose()) {
                this.mainController.gameOver();
                try {
                    this.addLosePage();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else this.updateBestScore();
        });
    }

    public void newLine() {
        this.addNewBlockLine(this.gameController.newBlockLine(Integer.parseInt(this.lblPoint.getText())+1));
    }

    public void columnHit(double index) {
        Platform.runLater(() -> {
            this.myBlock.stream()
                    .filter(i -> i instanceof BlockView)
                    .filter(i -> ((BlockView) i).getX() == index-(this.gameController.getDifferenceBonusNormal()-i.getStrokeWidth()/2))
                    .forEach(i -> this.normalBlockHit(i, 1));
        });
    }

    public void rowHit(double index) {
        Platform.runLater(() -> {
            this.myBlock.stream()
                    .filter(i -> i instanceof BlockView)
                    .filter(i -> ((BlockView) i).getY() == index-(this.gameController.getDifferenceBonusNormal()-i.getStrokeWidth()/2))
                    .forEach(i -> this.normalBlockHit(i, 1));
        });
    }

    public void blockHit (List<Shape> blockList, int amount) {
        for (Shape block : blockList)
            if(block instanceof BlockView)
                this.normalBlockHit(block, amount);
            else this.bonusBlockHit(block);
    }

    private void normalBlockHit(Shape block, int amount) {
        Platform.runLater(() -> {
            BlockView blockHitted = (BlockView) block;
            blockHitted.getHit(amount);
            if (blockHitted.deletedBlock()) {
                this.BlockPane.getChildren().remove(blockHitted);
                this.BlockPane.getChildren().remove(blockHitted.getText());
                this.myBlock.remove(block);
            }
        });
    }

    private void bonusBlockHit(Shape bonusBlock) {
        Platform.runLater(() -> {
            BonusViewImpl bonusHitted = (BonusViewImpl) bonusBlock;
            BonusType bt = bonusHitted.hit();
            if(bt == BonusFactoryImpl.bonusType.ADDBALL || bt == BonusFactoryImpl.bonusType.COIN){
                this.BlockPane.getChildren().remove(bonusBlock);
                this.myBlock.remove(bonusBlock);
            }
        });
    }

    private void incrementPointLabel() {
        this.lblPoint.setText(
                Integer.toString(Integer.parseInt(this.lblPoint.getText()) + 1));
    }

    private void removeBonus() {
        List<Shape> tmpBonus = new ArrayList<>();
        final int rowDelete = 5;
        this.myBlock.stream()
                .filter(i -> i instanceof BonusView)
                .filter(i -> ((BonusView) i).getPosition().getY() == (rowDelete * 50) + this.gameController.getHeaderY() + this.gameController.getDifferenceBonusNormal() || ((BonusView) i).ishitted())
                .forEach(i -> {
                    this.BlockPane.getChildren().remove(i);
                    tmpBonus.add(i);
                });

        tmpBonus.forEach(i -> this.myBlock.remove(i));
    }

    public void clickPause() {
        this.mainController.pauseGame();
        this.pauseController.apriPause();
    }

    public void clickHelp() {
        this.mainController.pauseGame();
        this.helpController.openHelp();
    }


    /*EASTER EGG*/

    public void clickRight() {
        this.btnEasterEggRight.setDisable(true);
        this.easterEgg++;
        if (this.easterEgg == 4) {
            this.runEasterEgg();
        }
    }

    public void clickLeft() {
        this.btnEasterEggLeft.setDisable(true);
        this.easterEgg++;
        if (this.easterEgg == 4) {
            this.runEasterEgg();
        }
    }

    public void clickTop() {
        this.btnEasterEggTop.setDisable(true);
        this.easterEgg++;
        if (this.easterEgg == 4) {
            this.runEasterEgg();
        }
    }

    public void clickBottom() {
        this.btnEasterEggBottom.setDisable(true);
        this.easterEgg++;
        if (this.easterEgg == 4) {
            this.runEasterEgg();
        }
    }

    private void runEasterEgg(){
        ImageView img = new ImageView();
        img.setImage(new Image(String.valueOf(ClassLoader.getSystemResource("images/EasterEgg.png"))));
        img.setFitHeight(225);
        img.setFitWidth(400);
        img.setX(-17.5);
        img.setY(100);
        this.GameBorderPane.getChildren().add(img);
        for(int i = 0; i < 100; i++){ this.gameController.addBall(); this.incrementPointLabel();}
    }

}