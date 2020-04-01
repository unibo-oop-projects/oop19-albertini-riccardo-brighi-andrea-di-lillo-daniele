package controller;

import controller.mainController.MainController;
import controller.mainController.MainControllerImpl;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.image.Image;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import model.block.Block;
import javafx.fxml.FXML;
import javafx.scene.Node;

import java.awt.*;
import java.io.IOException;
import java.util.List;
import java.util.Map.Entry;

import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.util.*;
import java.util.*;
import javafx.geometry.*;
import model.block.BlockImpl;
import model.block.BlockView;

/**
 * The Controller related to the blockPage.fxml GUI.
 *
 */
public final class BLKController {

    @FXML
    private Pane BlockPane;

    @FXML
    private GridPane Grid;

    @FXML
    private Label lblPoint;

    @FXML
    private Label lblTopScore;

    /*Pause Controller*/
    PauseController pauseController;

    /*Main Controller*/
    MainController mainController;

    /*Random value of Block*/
    private Random rand = new Random();

    /*Max number of Block in one line*/
    private final int maxBlockOnLine = 6;

    /*Max value in a box*/
    private final int maxValue = 98;

    /*Standard number of lines*/
    private final int stndLineNumber = 3;

    /*My Map*/
    private Map<Pair<BlockView, Text>, Pair<Integer,Integer>> myBlock = new HashMap<>();

    public void initialize() throws IOException {

        /* Aggiungiamo pagina Pause */
        FXMLLoader loader = new FXMLLoader(getClass().getResource("./../layouts/pause.fxml"));
        Pane panePause = (Pane)loader.load();
        pauseController = loader.<PauseController>getController();
        BlockPane.getChildren().add(panePause);

        /* Send main controller to Pause Controller*/
        this.mainController = new MainControllerImpl();
        this.pauseController.setMainController(this.mainController);

        //this.setSpace();

        myBlock = this.createMap();

        this.setGrid(myBlock);

        //this.setupColumn();
    }

    public void setSpace () {

        /*NB. Set BlockSize at 46 (just 50 - 4 of padding) if use this method*/

        //Grid.setHgap(4); //horizontal gap in pixels
        //Grid.setVgap(4); //vertical gap in pixels

        //Grid.setPadding(new Insets(4, 4, 4, 4));
    }

    public void setupColumn() {

        for(int i= 0; i<= maxBlockOnLine+1; i++) {
            /*Setup for each block*/
            //ColumnConstraints cc = new ColumnConstraints(new BlockImpl().getBlockSize());
            //Grid.getColumnConstraints().add(cc);
            /*RowConstraints rc = new RowConstraints(new Block().getBlockSize());
            Grid.getRowConstraints().add(rc);*/
        }

    }

    public Pair<BlockView, Text> newBlock(int x, int y, int n) {

        final BlockView block = new BlockView(x, y, n);

        block.setWidth(50);
        block.setHeight(50);

        String color = "verde";

        if(n<20) color = "rosso";
        else if (n<40) color = "giallo";
        else if (n<60) color = "blu";

        block.setFill(new ImagePattern(new Image("./images/bottone_"+color+".png")));

        Text value = new Text(Integer.toString(n));
        value.setFill(Color.WHITE);
        value.setStyle("-fx-font: 24 arial;");

        block.setId(x+","+y);

        /*Questo controllo ci permette di aggiungere la riga iniziale vuota
        * e mettere random i blocchi in una riga*/

        if(x/50 == 0) { block.setVisible(false); value.setVisible(false); }

        return new Pair<>(block, value);
    }

    public void addBlock(Pair<BlockView, Text> myPair, int x, int y) {

        StackPane sp = new StackPane();
        sp.getChildren().addAll(myPair.getKey(), myPair.getValue());

        Grid.add(sp, y, x);

        /*Grid setup*/
        Grid.setFillWidth(sp, true);
    }

    public Map<Pair<BlockView, Text>, Pair<Integer,Integer>> createMap() {

        Map<Pair<BlockView, Text>, Pair<Integer,Integer>> tmpMap = new HashMap<>();

        /*Value of the Block*/
        int n = rand.nextInt(maxValue)+1;

        for(int x = 1; x <= stndLineNumber; x++) {
            for (int y = 0; y <= maxBlockOnLine; y++) {
                Pair<BlockView, Text> block = this.newBlock(x*50, y*50, n);
                tmpMap.put(
                        block,
                        new Pair<>(x, y));
            }

            n = rand.nextInt(maxValue)+1;
        }

        return tmpMap;
    }

    public void setGrid(Map<Pair<BlockView, Text>, Pair<Integer,Integer>> map) {

        /*Puliamo la Grid*/
        Grid.getChildren().clear();

        this.EmptyLine();

        for (Entry<Pair<BlockView, Text>, Pair<Integer, Integer>> entry : map.entrySet()){
            this.addBlock(entry.getKey(), entry.getValue().getKey(), entry.getValue().getValue());
        }

    }

    public List<Pair<Pair<BlockView, Text>, Pair<Integer, Integer>>> newBlockLine (int x) {

        List<Pair
                <Pair<BlockView, Text>, Pair<Integer, Integer>>
                > tmpLine = new ArrayList<>();

        /*Random value of Block*/
        Random rand = new Random();

        /*Value of the Block*/
        int n = rand.nextInt(maxValue)+1;

        for(int y = 0; y <= maxBlockOnLine; y++){
            tmpLine.add(
                    new Pair<>(this.newBlock(x*50, y*50, n), new Pair<>(x, y)));
        }

        return tmpLine;
    }

    public void addNewBlockLine (List<Pair<Pair<BlockView, Text>, Pair<Integer, Integer>>> list) {

        Map<Pair<BlockView, Text>, Pair<Integer,Integer>> tmpMap = new HashMap<>();

        for(Pair<Pair<BlockView, Text>, Pair<Integer, Integer>> tmp : list) {
            tmpMap.put(tmp.getKey(), new Pair<>(tmp.getValue().getKey(), tmp.getValue().getValue()));
        }

        for (Entry<Pair<BlockView, Text>, Pair<Integer, Integer>> entry : myBlock.entrySet()){

            entry.getKey().getKey().setX((entry.getKey().getKey().getX()+1)*50);
            tmpMap.put(entry.getKey(), new Pair<>(entry.getValue().getKey()+1, entry.getValue().getValue()));
        }

        this.myBlock = tmpMap;
    }

    public void EmptyLine() {

        for(int i = 0; i<= maxBlockOnLine; i++) {
            Pair<BlockView, Text> blc = this.newBlock(0, i*50, 0);
            this.addBlock(blc, 0, i);
        }

    }

    // Method for hit a Block in Gridpane
    public void blockHit(int col, int row) {

        for (Entry<Pair<BlockView, Text>, Pair<Integer, Integer>> entry : myBlock.entrySet()){
            if(entry.getValue().getKey().equals(col) &&
                entry.getValue().getValue().equals(row)){

                entry.getKey().getKey().getHit();
                if(entry.getKey().getKey().getNumber() == 0) entry.getKey().getValue().setVisible(false);
                else entry.getKey().getValue().setText(Integer.toString(entry.getKey().getKey().getNumber()));

            }
        }
    }

    public void incrementPointLabel() {
        this.lblPoint.setText(
                Integer.toString(Integer.parseInt(this.lblPoint.getText())+1)
        );
    }

    public void clickPause(MouseEvent mouseEvent) throws IOException {
        System.out.println("Pause.");
        this.pauseController.apriPause();
}

    public void clickHelp(MouseEvent mouseEvent) {
        /*this.addNewBlockLine(this.newBlockLine(1));
        this.setGrid(this.myBlock);*/

        /*this.blockHit(2, 2);
        this.setGrid(this.myBlock);*/

        //this.incrementPointLabel();
    }

}