package controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class HelpController {

    @FXML
    private VBox exchangeable_part;

    @FXML
    public void backHome() throws Exception{
        System.out.println("Home!!!");
        BorderPane pane = FXMLLoader.load(ClassLoader.getSystemResource("layouts/main.fxml"));
        exchangeable_part.getChildren().setAll(pane.getCenter());
        //reindirizza alla pagina Home
    }
}
