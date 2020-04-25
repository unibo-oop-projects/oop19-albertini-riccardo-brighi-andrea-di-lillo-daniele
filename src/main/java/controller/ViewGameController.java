package controller;

import controller.mainController.MainController;
import controller.mainController.MainControllerImpl;
import controller.mouseActions.MouseMovement;
import element.Point2D;
import element.Point2DImpl;
import javafx.animation.Interpolator;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Shape;
import javafx.scene.text.Text;
import javafx.fxml.FXML;

import java.io.IOException;
import java.util.List;
import java.util.Map.Entry;

import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.animation.*;
import javafx.scene.layout.*;
import javafx.util.*;

import java.util.*;
import java.util.stream.Collectors;

import model.block.BlockView;
import utility.BallColor;
import view.ball.BallView;
import view.ball.BallViewFactory;
import view.ball.BallViewFactoryImpl;

/**
 * The Controller related to the gamePage.fxml GUI.
 */
public final class ViewGameController {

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

    /*Pause Controller*/
    private PauseController pauseController;

    /*FinalPage Controller*/
    private FinalPageController finalPageController;

    /*Main Controller*/
    private MainController mainController;

    private MouseMovement ms;

    /*Random value of Block*/
    private final Random rand = new Random();

    /*Max number of Block in one line*/
    private final int maxBlockOnLine = 6;

    /*Max value in a box*/
    private int maxValue = 10;

    /*Standard number of lines*/
    private final int stndLineNumber = 1;

    private final int headerY = 120;

    /*My Map*/
    private Map<Shape, Text> myBlock = new HashMap<>();

    BallViewFactory ball = new BallViewFactoryImpl();

    public void initialize() throws IOException {

        this.addPausePage();

        /* Send main controller to Pause Controller*/
        this.mainController = new MainControllerImpl(this);
        this.pauseController.setMainController(this.mainController);

        Set<Point2D> firstPosition = new HashSet<>();
        firstPosition.add(this.mainController.getStartPosition().get());
        this.drawBalls(firstPosition);

        this.lblTopScore.setText(this.lblTopScore.getText() + Integer.toString(this.mainController.getPlayerBestScore()));

        this.createMap();

        this.setMap();

        this.ms = new MouseMovement(this.GameBorderPane, this.mainController);

    }

    private Pair<Integer, Integer> getPosition(Shape sh) {
        if (sh instanceof BlockView)
            return new Pair<>((int) ((BlockView) sh).getX(), (int) ((BlockView) sh).getY());
        /*else    return new Pair<>(Integer.valueOf((int) ((BlockView) sh).getX()),Integer.valueOf((int) ((BlockView) sh).getY()));*/

        return null;
    }

    private void addPausePage() throws IOException {
        /* Aggiungiamo pagina Pause */
        FXMLLoader loaderPause = new FXMLLoader(getClass().getResource("./../layouts/pause.fxml"));
        Pane panePause = (Pane) loaderPause.load();
        this.pauseController = loaderPause.<PauseController>getController();
        this.MainPane.getChildren().add(panePause);
    }

    private void addLosePage() throws IOException {

        FXMLLoader loaderEndGame = new FXMLLoader(getClass().getResource("./../layouts/endGamePage.fxml"));
        Parent root = loaderEndGame.load();
        //Set Y of second scene to Height of window
        root.translateYProperty().set(this.MainPane.getScene().getHeight());
        //Add second scene. Now both first and second scene is present
        this.MainPane.getChildren().add(root);

        this.finalPageController = loaderEndGame.<FinalPageController>getController();
        this.finalPageController.setPlayerScore(Integer.parseInt(this.lblPoint.getText()));

        //Create new TimeLine animation
        Timeline timeline = new Timeline();
        //Animate Y property
        KeyValue kv = new KeyValue(root.translateYProperty(), 0, Interpolator.EASE_IN);
        KeyFrame kf = new KeyFrame(Duration.seconds(1.8), kv);
        timeline.getKeyFrames().add(kf);
        timeline.play();

    }

    public Map<Shape, Text> getMyBlock() {
        return this.myBlock;
    }

    public void drawBalls(final Set<Point2D> point2DSet) {
        Platform.runLater(() -> {
            this.BlockPane.getChildren().removeIf(i -> i instanceof BallView);
            this.BlockPane.getChildren()
                    .addAll(point2DSet.stream()
                            .map(i -> ball.standardBalls(i, 8, BallColor.WHITE)) /*getColor da dani*/
                            .collect(Collectors.toSet()));
        });
    }

    private boolean setNormalBlock(){
        if (this.rand.nextInt(100) % 2 == 0)
            return true;
        return false;
    }

    private boolean setSpecialBlock() {
        int specialValue = this.rand.nextInt(100);
        if (specialValue % 20 == 0)
            return true;
        return false;
    }

    private void setTextFormat(Text txt, String color, int value) {
        txt.setText(Integer.toString(value));
        txt.setFill(Color.valueOf(color));
        txt.setStyle("-fx-font: 18 arial;");
    }

    private Pair<Shape, Text> newBlock(int x, int y, int n) {
        final BlockView block = new BlockView(x, y, n);

        Text value = new Text();

        if (n >= 10) {
            value.setX(x + 16);
        } else {
            value.setX(x + 20);
        }

        value.setY(y+30);
        this.setTextFormat(value, block.getColorValue(), n);

        return new Pair<>(block, value);
    }

    private Shape newSpecialBlock(int x, int y, String type) {
        Shape ball = new BallViewFactoryImpl().standardBalls(
                new Point2DImpl(x, y), 8, BallColor.AQUA_MARINE
        );

        return ball;
    }

    private void createMap() {
        int n = this.rand.nextInt(this.maxValue) + 1;

        for (int y = 50; y <= this.stndLineNumber * 50; y += 50) {
            for (int x = 0; x <= this.maxBlockOnLine * 50; x += 50) {
                /*if (this.setSpecialBlock())
                    block = new Pair<>(this.newSpecialBlock(x, y, null), new Text());
                else*/

                Pair<Shape, Text> block = this.newBlock(x, y+this.headerY, n);
                if (this.setNormalBlock()) {
                    this.myBlock.put(block.getKey(), block.getValue());
                }
            }
            n = this.rand.nextInt(this.maxValue) + 1;
        }
    }

    private void setMap() {
        this.deleteAllBlocks();
        for (Entry<Shape, Text> entry : this.myBlock.entrySet()) {
            this.BlockPane.getChildren().addAll(entry.getKey(), entry.getValue());
        }
    }

    private void deleteAllBlocks(){
        for(Entry<Shape, Text> entry : this.myBlock.entrySet()){
            this.BlockPane.getChildren().remove(entry.getKey());
            this.BlockPane.getChildren().remove(entry.getValue());
        }
    }

    public List<Pair<Shape, Text>> newBlockLine(int y) {
        List<Pair<Shape, Text>> tmpLine = new ArrayList<>();

        this.maxValue += 15;
        int n = this.rand.nextInt(maxValue) + 1;

        for (int x = 0; x <= this.maxBlockOnLine * 50; x += 50) {
            /*if (setSpecialBlock())
                tmpLine.add(
                        new Pair<>(
                                new Pair<>(this.newSpecialBlock(x, y, null), new Text()),
                                new Pair<>(x, y)));
            else*/
            if(this.setNormalBlock()) tmpLine.add(this.newBlock(x, y + 50 + this.headerY, n));
        }
        return tmpLine;
    }

    public void addNewBlockLine(List<Pair<Shape, Text>> list) throws IOException {
        this.deleteAllBlocks();
        Map<Shape, Text> tmpMap = new HashMap<>();

        for (Pair<Shape, Text> tmp : list) {
            tmpMap.put(tmp.getKey(), tmp.getValue());
        }

        for (Entry<Shape, Text> entry : this.myBlock.entrySet()) {
            int y = this.getPosition(entry.getKey()).getValue() + 50;
            if(entry.getKey() instanceof BlockView){
                BlockView block = (BlockView) entry.getKey();
                block.setY(y);
                entry.getValue().setY(y+30);
            }else {
                /*FARE BLOCCHI SPECIALI*/
            }
            tmpMap.put(entry.getKey(), entry.getValue());
        }

        this.myBlock = tmpMap;

        this.setMap();
        this.incrementPointLabel();

        if (this.checkLose()) { this.mainController.gameOver(); this.addLosePage(); }
    }

    public void newLine() throws IOException {
        this.addNewBlockLine(this.newBlockLine(0));
    }

    public boolean normalBlockHit(Shape block, int amount) {
        for (Entry<Shape, Text> entry : this.myBlock.entrySet()) {
            if (entry.getKey().equals(block)) {
                BlockView blockHitted = (BlockView) entry.getKey();
                System.out.println(blockHitted.getBi().getValueBlock());
                blockHitted.getHit(amount);
                if (!blockHitted.deletedBlock()) {
                    this.setTextFormat(
                            entry.getValue(),
                            blockHitted.getColorValue(),
                            blockHitted.getBi().getValueBlock()
                    );

                    if(Integer.parseInt(entry.getValue().getText()) < 10 && ((BlockView) entry.getKey()).getX() == entry.getValue().getX()-16)
                        entry.getValue().setX(entry.getValue().getX()+4);
                } else {
                    this.BlockPane.getChildren().remove(entry.getKey());
                    this.BlockPane.getChildren().remove(entry.getValue());

                    this.myBlock.remove(entry.getKey());
                }
                return true;
            }
        }
        return false;
    }

    public boolean specialBlockHit(Shape specialBlock, String type) {

        for (Entry<Shape, Text> entry : this.myBlock.entrySet()) {
            if (entry.getKey().equals(specialBlock)) {

                entry.getKey().setVisible(false);

                return true;
            }
        }

        return false;
    }

    public void incrementPointLabel() {
        this.lblPoint.setText(
                Integer.toString(Integer.parseInt(this.lblPoint.getText()) + 1)
        );
    }

    public boolean checkLose() {
        for (Entry<Shape, Text> entry : this.myBlock.entrySet()) {
            if(entry.getKey() instanceof BlockView)
            if (this.getPosition(entry.getKey()).getValue().equals((7 * 50)+this.headerY) &&
                    !((BlockView) entry.getKey()).deletedBlock()) {
                return true;
            }
        }
        return false;
    }

    public void clickPause(MouseEvent mouseEvent) throws IOException {

        /*List<Shape> tmp = new ArrayList<>();

        for (Entry<Shape, Text> entry : this.myBlock.entrySet())
            tmp.add(entry.getKey());

        for(Shape s : tmp)
        this.normalBlockHit(s, 1);*/

        System.out.println("Pause.");
        this.mainController.pauseGame();
        this.pauseController.apriPause();
    }

    public void clickHelp(MouseEvent mouseEvent) throws IOException {
        this.addNewBlockLine(this.newBlockLine(0));
    }

}