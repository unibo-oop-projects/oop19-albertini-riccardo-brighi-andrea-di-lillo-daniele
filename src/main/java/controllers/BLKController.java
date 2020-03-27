package controllers;

import Model.Block.Block;
import javafx.fxml.FXML;
import javafx.scene.Node;
import java.util.Map.Entry;

import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.util.*;
import java.util.*;
import javafx.geometry.*;
/*
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
*/

/**
 * The Controller related to the main.fxml GUI.
 *
 */
public final class BLKController {

    @FXML
    private GridPane Grid;

    /*Random value of Block*/
    private Random rand = new Random();

    /*Max number of Block in one line*/
    private final int maxBlockOnLine = 6;

    /*Standard number of lines*/
    private final int stndLineNumber = 7;

    /*My Map*/
    private Map<Block, Pair<Integer,Integer>> myBlock = new HashMap<>();

    public void initialize() throws InterruptedException {
        Pane root = new Pane();

        Grid.setPadding(new Insets(0, 1, 1, 1));

        this.setupColumn();

        myBlock = this.createMap();

        this.setGrid(myBlock);

        /////////////////////////////////////

        /*myBlock = this.addNewBlockLine(this.newBlockLine(1));

        this.setGrid(myBlock);*/

        /*      TEST
        List<Block> test = this.newBlockLine(0);

        for(Block a : test){
           myBlock.put(a, new Pair<>(a.getPosx(), a.getPosy()));
        }*/
    }

    private void setupColumn(){

        for(int i= 0; i<stndLineNumber; i++) {
            /*Setup for each block*/
            ColumnConstraints cc = new ColumnConstraints(49.7); /*non mi odiare pado ahah*/
            //cc.setPercentWidth(50);
            Grid.getColumnConstraints().add(cc);
        }

    }

    private Block newBlock(int x, int y, int n) {

        final Block block = new Block();

        block.inizializeBlock(x, y, n);

        if(n<20){ block.setStyle("-fx-border-color: red; -fx-text-fill: red; -fx-font-size: 25;"); }
        else if (n<40){ block.setStyle("-fx-border-color: yellow; -fx-text-fill: yellow; -fx-font-size: 25;"); }
        else if (n<60){ block.setStyle("-fx-border-color: blue; -fx-text-fill: blue; -fx-font-size: 25;"); }
        else block.setStyle("-fx-border-color: green; -fx-text-fill: green; -fx-font-size: 25;");

        block.setText(Integer.toString(n));
        block.setId(x+","+y);

        /*Questo controllo ci permette di aggiungere la riga iniziale vuota
        * e mettere random i blocchi in una riga*/

        if(x == 0 || rand.nextInt(1000)%2 == 0) block.setVisible(false);

        return block;
    }

    private void addBlock(Block blc) {
        Grid.add(blc, blc.getPosy(), blc.getPosx());

        /*Grid setup*/
        Grid.setFillWidth(blc, true);
        blc.setMaxWidth(Double.MAX_VALUE);
        blc.setAlignment(Pos.CENTER);
        Grid.setHalignment(blc, HPos.RIGHT);
    }

    private List<Block> newBlockLine (int x){

        List<Block> tmpLine = new ArrayList<>();

        /*Random value of Block*/
        Random rand = new Random();

        /*Value of the Block*/
        int n = rand.nextInt(100);

        for(int y = 0; y <= maxBlockOnLine; y++){
            tmpLine.add(
                    this.newBlock(x, y, n));
        }

        return tmpLine;
    }

    private Map<Block, Pair<Integer,Integer>> createMap(){

        Map<Block, Pair<Integer,Integer>> tmpMap = new HashMap<>();

        /*Value of the Block*/
        int n = rand.nextInt(100);

        for(int x = 1; x <= stndLineNumber; x++) {
            for (int y = 0; y <= maxBlockOnLine; y++) {
                Block block = this.newBlock(x, y, n);
                tmpMap.put(
                        block,
                        new Pair<>(x, y));
            }

            n = rand.nextInt(90)+10;
        }

        return tmpMap;
    }

    private void setGrid(Map<Block, Pair<Integer,Integer>> map){

        /*Puliamo la Grid*/
        Grid.getChildren().clear();

        this.EmptyLine();

        for (Entry<Block, Pair<Integer, Integer>> entry : map.entrySet()){
            this.addBlock(entry.getKey());
        }

    }

    private Map<Block, Pair<Integer,Integer>> addNewBlockLine (List<Block> list){

        Map<Block, Pair<Integer,Integer>> tmpMap = new HashMap<>();

        for(Block tmp : list) {
            tmpMap.put(tmp, new Pair<>(tmp.getPosx(), tmp.getPosy()));
            System.out.println("value: "+tmp.getNumber()+", x: "+tmp.getPosx()+", y: "+tmp.getPosy());
        }

        for (Entry<Block, Pair<Integer, Integer>> entry : myBlock.entrySet()){
            entry.getKey().incPosx();
            tmpMap.put(entry.getKey(), new Pair<>(entry.getValue().getKey()+1, entry.getValue().getValue()));
        }

        return tmpMap;
    }

    private void EmptyLine(){

        for(int i = 0; i<= 7; i++) {
            Block blc = this.newBlock(0, i, 0);
            this.addBlock(blc);
        }

    }

    // Method for finding Block in Gridpane
    private Block getNode(GridPane gridPane, int col, int row) {
        for (Node node : gridPane.getChildren()) {
            if (GridPane.getColumnIndex(node) == col && GridPane.getRowIndex(node) == row) {
                return (Block) node;
            }
        }
        return null;
    }

    public void clickPause(MouseEvent mouseEvent) {
        /**/
    }
}