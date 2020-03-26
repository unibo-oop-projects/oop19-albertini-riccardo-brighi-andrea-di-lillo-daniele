package controllers;

import Model.Player.Player;
import Model.Player.PlayersCollection;
import Model.Player.PlayersCollectionImpl;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;

public class PlayerInsertionPage {

    @FXML
    private Button btnGetBack;

    @FXML
    private Button btnSelect;

    @FXML
    private Label lblControl;

    @FXML
    private TextField txtTextBox;

    @FXML
    private BorderPane mainPageContent;

    private int paginaChiamante = 0;

    public PlayerInsertionPage(){}
    public PlayerInsertionPage(int data){
        this.paginaChiamante = data;
    }

    @FXML
    public void btnSelect_onClick() throws Exception {
        String name = txtTextBox.getText();
        int presente = 0;
        //lettura file di dati sui Player
        try(final ObjectInputStream in = new ObjectInputStream(new FileInputStream("./fileLeaderboard.ser"))){
            PlayersCollectionImpl coll = (PlayersCollectionImpl)in.readObject();
            System.out.println(coll);
            for(Player p:coll.getPlayers()){
                if(p.getName().equals(name)){
                    presente = 1;
                }
            }
            if(presente == 1)
                System.out.println("Presente");
            else
                System.out.println("Assente");

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void  btnGetBack_onClick() throws IOException {
        if(paginaChiamante == 0) {
            BorderPane pane = FXMLLoader.load(ClassLoader.getSystemResource("layouts/main.fxml"));
            mainPageContent.getChildren().setAll(pane);
        } else {
            Pane pane = FXMLLoader.load(ClassLoader.getSystemResource("layouts/endGamePage.fxml"));
            mainPageContent.getChildren().setAll(pane);
        }
    }



}
