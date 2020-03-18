package controllers;

import com.google.common.collect.ImmutableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

/**
 * The Controller related to the main.fxml GUI.
 *
 */
public final class UIController implements Initializable  {


    @FXML
    public void clickHelp(){
        System.out.println("HELP!!!!");
        //reindirizza alla pagina di aiuto
    }

    @FXML
    public void clickPlay() {
        System.out.println("PLAY!!!");
        //reindirizza alla pagina del gioco
    }

    @FXML
    public void clickShop(){
        System.out.println("SHOP!!!");
        //reindirizza alla pagina dello shop
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        System.out.println("start initialize main page");
    }
}
