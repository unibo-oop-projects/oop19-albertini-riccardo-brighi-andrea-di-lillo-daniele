package controllers;

import Model.Block.Block;
import javafx.fxml.FXML;
import javafx.scene.Node;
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
    Random rand = new Random();

    public void initialize() throws InterruptedException {
        Pane root = new Pane();

        Map<Block, Pair<Integer,Integer>> myBlock = new HashMap<>();

        Grid.setPadding(new Insets(0, 1, 1, 1));

        this.createGrid(myBlock);

        List<Pair<Block, Pair<Integer, Integer>>> test = this.newBlockLine(8);

        for(Pair<Block, Pair<Integer, Integer>> a : test){
            this.addBlock(a.getKey());
        }

        //Block tmp = getNode(this.Grid, 3, 3);
    }

    private Block newBlock(int x, int y, int n) {

        final Block block = new Block();

        block.inizializeBlock(x, y, n);

        if(n<20){ block.setStyle("-fx-border-color: red; -fx-text-fill: red; -fx-font-size: 25px;"); }
        else if (n<40){ block.setStyle("-fx-border-color: yellow; -fx-text-fill: yellow; -fx-font-size: 25px;"); }
        else if (n<60){ block.setStyle("-fx-border-color: blue; -fx-text-fill: blue; -fx-font-size: 25px;"); }
        else block.setStyle("-fx-border-color: green; -fx-text-fill: green; -fx-font-size: 25px;");

        block.setText(Integer.toString(n));
        block.setId(x+","+y);

        /*Questo controllo ci permette di aggiungere la riga iniziale vuota
        * e mettere random i blocchi in una riga*/

        if(x == 0 || rand.nextInt(1000) %2 == 0) block.setVisible(false);

        return block;
    }

    private void addBlock(Block blc) {

        Grid.add(blc, blc.getPosy(), blc.getPosx(), 1,  1);

        /*Grid setup*/
        Grid.setFillWidth(blc, true);
        blc.setMaxWidth(Double.MAX_VALUE);
        blc.setAlignment(Pos.CENTER);
        Grid.setHalignment(blc, HPos.RIGHT);

    }

    private List<Pair<Block, Pair<Integer, Integer>>> newBlockLine (int x){

        List<Pair<Block, Pair<Integer, Integer>>> tmpLine = new ArrayList<>();

        /*Random value of Block*/
        Random rand = new Random();

        /*Value of the Block*/
        int n = rand.nextInt(100);

        for(int y = 0; y <= 7; y++){
            tmpLine.add(new Pair<>(
                    this.newBlock(x, y, n), new Pair<>(x, y)
            ));
        }

        return tmpLine;
    }

    private void createGrid(Map<Block, Pair<Integer,Integer>> map){

        /*Value of the Block*/
        int n = rand.nextInt(100);

        for(int x = 0; x <= 7; x++) {

            /*Setup for each block*/
            ColumnConstraints cc = new ColumnConstraints(40, 100, 150);
            Grid.getColumnConstraints().add(cc);
            cc.setHgrow(Priority.ALWAYS);

            for (int y = 0; y <= 7; y++) {

                Block block = this.newBlock(x, y, n);
                this.addBlock(block);
                if(x!=0) map.put(
                        block,
                        new Pair<>(x, y));
            }

            n = rand.nextInt(90)+10;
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

}