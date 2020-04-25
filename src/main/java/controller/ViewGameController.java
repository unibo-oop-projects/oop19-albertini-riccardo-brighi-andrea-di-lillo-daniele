package controller;

import controller.mainController.MainController;
import controller.mainController.MainControllerImpl;
import controller.mouseActions.MouseMovement;
import element.Elements;
import element.Point2D;
import element.Point2DImpl;
import javafx.animation.Interpolator;
import javafx.application.Platform;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Shape;
import javafx.scene.text.Text;
import javafx.fxml.FXML;

import java.awt.*;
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

import model.block.BlockImpl;
import model.block.BlockView;
import model.player.PlayersCollectionImpl;
import utility.BallColor;
import view.ball.BallView;
import view.ball.BallViewFactory;
import view.ball.BallViewFactoryImpl;

import javax.swing.*;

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
    private GridPane Grid;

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

    /*My Map*/
    private Map<Pair<Shape, Text>, Pair<Integer, Integer>> myBlock = new HashMap<>();

    BallViewFactory ball = new BallViewFactoryImpl();

    public void initialize() throws IOException {

        this.lblTopScore.setText(this.lblTopScore.getText() + Integer.toString(PlayersCollectionImpl.getLeaderboard().getCurrentPlayer().get().getBestScore()));

        this.addPausePage();

        /* Send main controller to Pause Controller*/
        this.mainController = new MainControllerImpl(this);
        this.pauseController.setMainController(this.mainController);

        Set<Point2D> firstPosition = new HashSet<>();
        firstPosition.add(this.mainController.getStartPosition().get());
        this.drawBalls(firstPosition);

        this.createMap();

        this.setGrid();

        this.ms = new MouseMovement(this.GameBorderPane, this.mainController);

        //this.setSpace();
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

    private void setSpace() {

        /*SET BLOCK SIZE AT 45.5 x 45.5*/
        this.Grid.setHgap(4); //horizontal gap in pixels
        this.Grid.setVgap(4); //vertical gap in pixels

        this.Grid.setPadding(new Insets(4, 4, 4, 4));

    }

    public void drawBalls(final Set<Point2D> point2DSet){
        Platform.runLater(() -> {
            this.GameBorderPane.getChildren().removeIf(i -> i instanceof BallView);
            this.GameBorderPane.getChildren()
                    .addAll(point2DSet.stream()
                            .map(i -> ball.standardBalls(i, 8, BallColor.WHITE))
                            .collect(Collectors.toSet()));
        });
    }

    public Map<Pair<Shape, Text>, Pair<Integer, Integer>> getMyBlock() {
        return this.myBlock;
    }

    private void setTextFormat(Text txt, String color, int value) {

        txt.setText(Integer.toString(value));
        txt.setFill(Color.valueOf(color));
        txt.setStyle("-fx-font: 16 arial;");

    }

    private Pair<Shape, Text> newBlock(int x, int y, int n) {

        final BlockView block = new BlockView(x, y, n);

        Text value = new Text();
        this.setTextFormat(value, block.getColorValue(), n);

        /*Questo controllo ci permette di aggiungere la riga iniziale vuota
         * e mettere random i blocchi in una riga*/

        if (x == 0 || this.rand.nextInt(100) % 2 == 0) {
            block.setVisible(false);
            value.setVisible(false);
        }

        return new Pair<>(block, value);
    }

    private Shape newSpecialBlock(int x, int y, String type) {
        Shape ball = new BallViewFactoryImpl().standardBalls(
                new Point2DImpl(x, y), 8, BallColor.AQUA_MARINE
        );

        return ball;
    }

    private void addBlock(Pair<Shape, Text> myPair, int x, int y) {
        StackPane sp = new StackPane();
        sp.getChildren().addAll(myPair.getKey(), myPair.getValue());

        sp.setLayoutX(x+25);
        sp.setLayoutY(y+25);
        this.GameBorderPane.getChildren().add(sp);
    }

    private void createMap() {
        /*Value of the Block*/
        int n = this.rand.nextInt(this.maxValue) + 1;
        Pair<Shape, Text> block = null;

        for (int y = 50; y <= this.stndLineNumber*50; y+=50) {
            for (int x = 0; x <= this.maxBlockOnLine*50; x+=50) {
                /*if (this.setSpecialBlock())
                    block = new Pair<>(this.newSpecialBlock(x, y, null), new Text());
                else*/
                    block = this.newBlock(x, y, n);

                if (block.getKey().isVisible())
                    this.myBlock.put(
                            block,
                            new Pair<>(x, y));
            }
            n = this.rand.nextInt(this.maxValue) + 1;
        }
    }

    private void deleteGrid() {
        Node result = null;
        ObservableList<Node> childrens = this.Grid.getChildren();

        this.Grid.getChildren().removeAll(childrens);
    }

    private void setGrid() {
        this.EmptyLine();

        for (Entry<Pair<Shape, Text>, Pair<Integer, Integer>> entry : this.myBlock.entrySet()) {
            this.addBlock(entry.getKey(), entry.getValue().getKey(), entry.getValue().getValue());
        }
    }

    private boolean setSpecialBlock() {
        int specialValue = this.rand.nextInt(100);
        if (specialValue % 20 == 0)
            return true;
        return false;
    }

    public List<Pair<Pair<Shape, Text>, Pair<Integer, Integer>>> newBlockLine(int y) {

        List<Pair<Pair<Shape, Text>, Pair<Integer, Integer>>> tmpLine = new ArrayList<>();

        this.maxValue += 15;
        int n = this.rand.nextInt(maxValue) + 1;

        for (int x = 0; x <= this.maxBlockOnLine*50; x+=50) {
            /*if (setSpecialBlock())
                tmpLine.add(
                        new Pair<>(
                                new Pair<>(this.newSpecialBlock(x, y, null), new Text()),
                                new Pair<>(x, y)));
            else*/
                tmpLine.add(
                        new Pair<>(this.newBlock(x, y+50, n), new Pair<>(x, y+50)));
        }

        return tmpLine;
    }

    public void addNewBlockLine(List<Pair<Pair<Shape, Text>, Pair<Integer, Integer>>> list) throws IOException {

        Map<Pair<Shape, Text>, Pair<Integer, Integer>> tmpMap = new HashMap<>();

        for (Pair<Pair<Shape, Text>, Pair<Integer, Integer>> tmp : list) {
            if (tmp.getKey().getKey().isVisible())
                tmpMap.put(tmp.getKey(), tmp.getValue());
        }

        for (Entry<Pair<Shape, Text>, Pair<Integer, Integer>> entry : this.myBlock.entrySet()) {
            int y = entry.getValue().getValue() + 50;
            try {
                BlockView block = (BlockView) entry.getKey().getKey();
                block.setY(y);
            } catch (Exception e) { }

            tmpMap.put(entry.getKey(), new Pair<>(entry.getValue().getKey(), y));
        }

        this.myBlock = tmpMap;

        this.setGrid();
        this.incrementPointLabel();

        if (this.checkLose()) this.addLosePage();
    }

    private void EmptyLine() {
        for (int i = 0; i <= this.maxBlockOnLine; i++) {
            Pair<Shape, Text> blc = this.newBlock(0, i * 50, 0);
            this.addBlock(blc, 0, i);
        }
    }

    private void removeBlock(Shape block) {
        this.myBlock.entrySet().removeIf(entry -> entry.getKey().getKey().equals(block));
    }

    private void updateMap() {
        List<Shape> list = new ArrayList<>();

        for (Entry<Pair<Shape, Text>, Pair<Integer, Integer>> entry : this.myBlock.entrySet()) {
            if (!entry.getKey().getKey().isVisible()) {
                list.add(entry.getKey().getKey());
            }
        }

        for (Shape sh : list)
            this.removeBlock(sh);

        this.setGrid();
    }

    public boolean normalBlockHit(Shape block, int amount) {
        boolean close = false;
        for (Entry<Pair<Shape, Text>, Pair<Integer, Integer>> entry : this.myBlock.entrySet()) {
            if (entry.getKey().getKey().equals(block)) {
                BlockView blockHitted = (BlockView) entry.getKey().getKey();
                blockHitted.getHit(amount);
                if(blockHitted.isVisible()) {
                    this.setTextFormat(
                            entry.getKey().getValue(),
                            blockHitted.getColorValue(),
                            blockHitted.getBi().getValueBlock()
                    );
                } else entry.getKey().getValue().setVisible(false);
                close = true;
            }
        }

        this.updateMap();
        return close;
    }

    public boolean specialBlockHit(Shape specialBlock, String type) {

        for (Entry<Pair<Shape, Text>, Pair<Integer, Integer>> entry : this.myBlock.entrySet()) {
            if (entry.getKey().getKey().equals(specialBlock)) {

                entry.getKey().getKey().setVisible(false);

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
        for (Entry<Pair<Shape, Text>, Pair<Integer, Integer>> entry : this.myBlock.entrySet()) {
            if (entry.getValue().getValue().equals(7*50) && entry.getKey().getKey().isVisible()) {
                return true;
            }
        }
        return false;
    }

    public void clickPause(MouseEvent mouseEvent) throws IOException {

        List<Shape> tmp = new ArrayList<>();

        for (Entry<Pair<Shape, Text>, Pair<Integer, Integer>> entry : this.myBlock.entrySet())
            tmp.add(entry.getKey().getKey());

        for(Shape s : tmp)
            this.normalBlockHit(s, 1);

        /*System.out.println("Pause.");
        this.pauseController.apriPause();*/
    }

    public void clickHelp(MouseEvent mouseEvent) throws IOException {
        this.addNewBlockLine(this.newBlockLine(1));
    }

}