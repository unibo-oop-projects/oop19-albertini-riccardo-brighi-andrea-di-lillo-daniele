package controllers;

import Models.Block;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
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

    public void initialize() {
        Pane root = new Pane();

        Map<Block, Pair<Integer,Integer>> myBlock = new HashMap<>();

        Grid.setPadding(new Insets(0, 1, 1, 1));

        Random rand = new Random();

        int n = rand.nextInt(100);

        for(int x = 0; x <= 6; x++) {

            ColumnConstraints cc = new ColumnConstraints(40, 100, 150);
            Grid.getColumnConstraints().add(cc);
            cc.setHgrow(Priority.ALWAYS);

            for (int y = 0; y <= 6; y++) {
                myBlock.put(addBlock(x, y, n), new Pair<>(x, y));
            }
            n = rand.nextInt(90)+10;
        }

    }

    private Block addBlock(int x, int y, int n) {

        final Block block = new Block();
        //String imgBlock;

        block.inizializeBlock(x, y, n);

        if(n<20){
            block.setStyle("-fx-border-color: red; -fx-text-fill: red; -fx-font-size: 25px;");
            //imgBlock = "images/bottone_rosso.png";
        }
        else if (n<40){
            block.setStyle("-fx-border-color: yellow; -fx-text-fill: yellow; -fx-font-size: 25px;");
            //imgBlock = "images/bottone_giallo.png";
        }
        else if (n<60){
            block.setStyle("-fx-border-color: blue; -fx-text-fill: blue; -fx-font-size: 25px;");
            //imgBlock = "images/bottone_blue.png";
        }
        else {
            block.setStyle("-fx-border-color: green; -fx-text-fill: green; -fx-font-size: 25px;");
            //imgBlock = "images/bottone_verde.png";
        }

        /*temp.setStyle("-fx-background-image: url('" + imgBlock + "'); " +
                "-fx-background-repeat: stretch;" );*/

        block.setText(Integer.toString(n));
        block.setId(x+","+y);
        Grid.add(block, y, x, 1,  1);

        Grid.setFillWidth(block, true);
        block.setMaxWidth(Double.MAX_VALUE);
        block.setAlignment(Pos.CENTER);
        Grid.setHalignment(block, HPos.RIGHT);

        return block;
    }
}
