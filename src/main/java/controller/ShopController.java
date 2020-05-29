package controller;

import javafx.fxml.FXML;

import javafx.scene.control.ScrollPane;

import javafx.scene.layout.HBox;
import javafx.scene.shape.Circle;
import javafx.stage.Window;
import model.player.Player;
import model.player.PlayersCollection;
import model.player.PlayersCollectionImpl;
import org.json.simple.parser.ParseException;

import java.awt.*;
import java.io.IOException;

public class ShopController {

    @FXML
    public ScrollPane scrollino;

    @FXML
    public HBox box;


    //TODO fare optional perchè si

    //optional vuoto se non c'è nessuno!!!
    //Player p = PlayersCollectionImpl.getLeaderboard().getCurrentPlayer().get();


    public ShopController() throws IOException, ParseException {
        //gestire le cose che ha già comprato lui
        //p.getUnlockedRadius();
        Circle a = new Circle(20);
        box.autosize();
        //scrollino.setContent(a);
    }

    private void update(){

    }





}
