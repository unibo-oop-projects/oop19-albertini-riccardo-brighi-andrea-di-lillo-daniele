package controller;

import controller.mainController.MainController;
import controller.mainController.MainControllerImpl;
import element.Elements;
import element.Point2D;
import element.Point2DImpl;
import javafx.animation.Interpolator;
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

import java.io.IOException;
import java.util.Map.Entry;

import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.animation.*;
import javafx.scene.layout.*;
import javafx.util.*;

import java.util.*;

import model.block.BlockView;
import model.player.PlayersCollectionImpl;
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

    /*Random value of Block*/
    private final Random rand = new Random();

    /*Max number of Block in one line*/
    private final int maxBlockOnLine = 6;

    /*Max value in a box*/
    private final int maxValue = 98;

    /*Standard number of lines*/
    private final int stndLineNumber = 1;

    /*My Map*/
    private Map<Pair<BlockView, Text>, Pair<Integer, Integer>> myBlock = new HashMap<>();

    public void initialize() throws IOException {

        this.lblTopScore.setText(this.lblTopScore.getText() + Integer.toString(PlayersCollectionImpl.getLeaderboard().getCurrentPlayer().get().getBestScore()));

        Node ball = new BallViewFactoryImpl().standardBalls(
                new Point2DImpl(150, 410), 8, BallColor.AQUA_MARINE
        );

        this.GameBorderPane.getChildren().add(ball);

        this.addPausePage();

        /* Send main controller to Pause Controller*/
        this.mainController = new MainControllerImpl(this);
        this.pauseController.setMainController(this.mainController);

        this.createMap();

        this.setGrid();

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

    public Map<Pair<BlockView, Text>, Pair<Integer, Integer>> getMyBlock() {
        return this.myBlock;
    }

    private void setTextFormat(Text txt, String color, int value) {

        txt.setText(Integer.toString(value));
        txt.setFill(Color.valueOf(color));
        txt.setStyle("-fx-font: 16 arial;");

    }

    private Pair<BlockView, Text> newBlock(int x, int y, int n) {

        final BlockView block = new BlockView(x * 50, y * 50, n);

        Text value = new Text();
        this.setTextFormat(value, block.getColorValue(), n);

        /*Questo controllo ci permette di aggiungere la riga iniziale vuota
         * e mettere random i blocchi in una riga*/

        if (x == 0 || this.rand.nextInt(1000) % 2 == 0) {
            block.setVisible(false);
            value.setVisible(false);
        }

        return new Pair<>(block, value);
    }

    private void addBlock(Pair<BlockView, Text> myPair, int x, int y) {

        StackPane sp = new StackPane();
        sp.getChildren().addAll(myPair.getKey(), myPair.getValue());

        this.Grid.add(sp, y, x);

    }

    private void createMap() {
        /*Value of the Block*/
        int n = this.rand.nextInt(this.maxValue) + 1;

        for (int x = 1; x <= this.stndLineNumber; x++) {
            for (int y = 0; y <= this.maxBlockOnLine; y++) {
                Pair<BlockView, Text> block = this.newBlock(x, y, n);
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

        for (Entry<Pair<BlockView, Text>, Pair<Integer, Integer>> entry : this.myBlock.entrySet()) {
            this.addBlock(entry.getKey(), entry.getValue().getKey(), entry.getValue().getValue());
        }

    }

    public List<Pair<Pair<BlockView, Text>, Pair<Integer, Integer>>> newBlockLine(int x) {

        List<Pair
                <Pair<BlockView, Text>, Pair<Integer, Integer>>
                > tmpLine = new ArrayList<>();

        int n = this.rand.nextInt(maxValue) + 1;

        for (int y = 0; y <= this.maxBlockOnLine; y++) {
            tmpLine.add(
                    new Pair<>(this.newBlock(x, y, n), new Pair<>(x, y)));
        }

        return tmpLine;
    }

    public void addNewBlockLine(List<Pair<Pair<BlockView, Text>, Pair<Integer, Integer>>> list) throws IOException {

        Map<Pair<BlockView, Text>, Pair<Integer, Integer>> tmpMap = new HashMap<>();

        for (Pair<Pair<BlockView, Text>, Pair<Integer, Integer>> tmp : list) {
            tmpMap.put(tmp.getKey(), tmp.getValue());
        }

        for (Entry<Pair<BlockView, Text>, Pair<Integer, Integer>> entry : this.myBlock.entrySet()) {
            int x = entry.getValue().getKey() + 1;
            entry.getKey()
                    .getKey().setX(x * 50);

            tmpMap.put(entry.getKey(), new Pair<>(x, entry.getValue().getValue()));
        }

        this.myBlock = tmpMap;

        this.setGrid();
        this.incrementPointLabel();

        if (this.checkLose()) this.addLosePage();
    }

    private void EmptyLine() {

        for (int i = 0; i <= this.maxBlockOnLine; i++) {
            Pair<BlockView, Text> blc = this.newBlock(0, i * 50, 0);
            this.addBlock(blc, 0, i);
        }

    }

    public boolean blockHit(Shape block, int amount) {

        for (Entry<Pair<BlockView, Text>, Pair<Integer, Integer>> entry : this.myBlock.entrySet()) {

            if (entry.getValue().getKey().equals(block)) {

                entry.getKey().getKey().getHit();
                if (entry.getKey().getKey().getNumber() == 0) entry.getKey().getValue().setVisible(false);
                else {
                    this.setTextFormat(
                            entry.getKey().getValue(),
                            entry.getKey().getKey().getColorValue(),
                            entry.getKey().getKey().getNumber()
                    );
                }

                this.setGrid();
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

        for (Entry<Pair<BlockView, Text>, Pair<Integer, Integer>> entry : this.myBlock.entrySet()) {
            if (entry.getValue().getKey().equals(7) && entry.getKey().getKey().isVisible()) {
                return true;
            }
        }

        return false;
    }

    public void clickPause(MouseEvent mouseEvent) throws IOException {
        System.out.println("Pause.");

        this.pauseController.apriPause();
    }

    public void clickHelp(MouseEvent mouseEvent) throws IOException {
        this.addNewBlockLine(this.newBlockLine(1));

        /*this.blockHit(1, 1);
        this.blockHit(2, 1);
        this.blockHit(3, 1);
        this.blockHit(4, 1);*/
    }

}