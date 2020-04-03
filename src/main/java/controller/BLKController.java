package controller;

import controller.mainController.MainController;
import controller.mainController.MainControllerImpl;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.image.Image;
import javafx.scene.text.Text;
import javafx.fxml.FXML;

import java.io.IOException;
import java.util.List;
import java.util.Map.Entry;

import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.util.*;
import java.util.*;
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
    private PauseController pauseController;

    /*Main Controller*/
    private MainController mainController;

    /*Random value of Block*/
    private final Random rand = new Random();

    /*Max number of Block in one line*/
    private final int maxBlockOnLine = 6;

    /*Max value in a box*/
    private final int maxValue = 99;

    /*Standard number of lines*/
    private final int stndLineNumber = 3;

    /*My Map*/
    private Map<Pair<BlockView, Text>, Pair<Integer,Integer>> myBlock = new HashMap<>();

    public void initialize() throws IOException {

        /* Aggiungiamo pagina Pause */
        FXMLLoader loader = new FXMLLoader(getClass().getResource("./../layouts/pause.fxml"));
        Pane panePause = (Pane)loader.load();
        this.pauseController = loader.<PauseController>getController();
        this.BlockPane.getChildren().add(panePause);

        /* Send main controller to Pause Controller*/
        this.mainController = new MainControllerImpl(this);
        this.pauseController.setMainController(this.mainController);

        this.createMap();

        this.setGrid();

        //this.setSpace();
    }
    
    public void setSpace () {

        /*SET BLOCK SIZE AT 45.5 x 45.5*/
        this.Grid.setHgap(4); //horizontal gap in pixels
        this.Grid.setVgap(4); //vertical gap in pixels

        this.Grid.setPadding(new Insets(4, 4, 4, 4));

    }

    public Map<Pair<BlockView, Text>, Pair<Integer,Integer>> getMyBlock () { return this.myBlock; }

    public Pair<BlockView, Text> newBlock(int x, int y, int n) {

        final BlockView block = new BlockView(x, y, n);

        block.setWidth(block.getBi().getBlockSize());
        block.setHeight(block.getBi().getBlockSize());

        String color = "verde";
        String colorValue = "40BC01";

        if(n<20){ color = "rosso"; colorValue = "FF0000"; }
        else if (n<40){ color = "giallo"; colorValue = "F2FF00"; }
        else if (n<60){ color = "blu"; colorValue = "0062FF"; }

        block.setFill(new ImagePattern(new Image("./images/bottone_"+color+".png")));

        Text value = new Text(Integer.toString(n));
        value.setFill(Color.valueOf(colorValue));
        value.setStyle("-fx-font: 16 arial;");

        /*Questo controllo ci permette di aggiungere la riga iniziale vuota
        * e mettere random i blocchi in una riga*/

        if(x/50 == 0 || this.rand.nextInt(1000)%2 == 0) { block.setVisible(false); value.setVisible(false); }

        return new Pair<>(block, value);
    }

    public void addBlock(Pair<BlockView, Text> myPair, int x, int y) {

        StackPane sp = new StackPane();
        sp.getChildren().addAll(myPair.getKey(), myPair.getValue());

        this.Grid.add(sp, y, x);

    }

    public void createMap() {
        /*Value of the Block*/
        int n = this.rand.nextInt(this.maxValue)+1;

        for(int x = 1; x <= this.stndLineNumber; x++) {
            for (int y = 0; y <= this.maxBlockOnLine; y++) {
                Pair<BlockView, Text> block = this.newBlock(x*50, y*50, n);
                this.myBlock.put(
                        block,
                        new Pair<>(x, y));
            }

            n = this.rand.nextInt(this.maxValue)+1;
        }
    }

    public void setGrid() {

        this.EmptyLine();

        for (Entry<Pair<BlockView, Text>, Pair<Integer, Integer>> entry : this.myBlock.entrySet()){
            this.addBlock(entry.getKey(), entry.getValue().getKey(), entry.getValue().getValue());
        }

    }

    public List<Pair<Pair<BlockView, Text>, Pair<Integer, Integer>>> newBlockLine (int x) {

        List<Pair
                <Pair<BlockView, Text>, Pair<Integer, Integer>>
                > tmpLine = new ArrayList<>();

        int n = this.rand.nextInt(maxValue)+1;

        for(int y = 0; y <= this.maxBlockOnLine; y++){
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

        for (Entry<Pair<BlockView, Text>, Pair<Integer, Integer>> entry : this.myBlock.entrySet()){

            entry.getKey().getKey().setX((entry.getKey().getKey().getX()+1)*50);
            tmpMap.put(entry.getKey(), new Pair<>(entry.getValue().getKey()+1, entry.getValue().getValue()));
        }

        this.myBlock = tmpMap;
        this.setGrid();

        if(this.checkLose()) System.out.println("Hai perso.");
    }

    public void EmptyLine() {

        for(int i = 0; i<= this.maxBlockOnLine; i++) {
            Pair<BlockView, Text> blc = this.newBlock(0, i*50, 0);
            this.addBlock(blc, 0, i);
        }

    }

    // Method for hit a Block in Gridpane
    public void blockHit(int col, int row) {

        for (Entry<Pair<BlockView, Text>, Pair<Integer, Integer>> entry : this.myBlock.entrySet()){
            if(entry.getValue().getKey().equals(col) &&
                entry.getValue().getValue().equals(row)){

                entry.getKey().getKey().getHit();
                if(entry.getKey().getKey().getNumber() == 0) entry.getKey().getValue().setVisible(false);
                else entry.getKey().getValue().setText(Integer.toString(entry.getKey().getKey().getNumber()));

                this.setGrid();
                break;
            }
        }

    }

    public void incrementPointLabel() {
        this.lblPoint.setText(
                Integer.toString(Integer.parseInt(this.lblPoint.getText())+1)
        );
    }

    public boolean checkLose() {

        for (Entry<Pair<BlockView, Text>, Pair<Integer, Integer>> entry : this.myBlock.entrySet()){
            if(entry.getValue().getKey().equals(7) && entry.getKey().getKey().isVisible())
                return true;
        }

        return false;
    }

    public void clickPause(MouseEvent mouseEvent) throws IOException {
        System.out.println("Pause.");

        this.pauseController.apriPause();
}

    public void clickHelp(MouseEvent mouseEvent) {
        this.addNewBlockLine(this.newBlockLine(1));

        //this.blockHit(2, 2);

        this.incrementPointLabel();
    }

}