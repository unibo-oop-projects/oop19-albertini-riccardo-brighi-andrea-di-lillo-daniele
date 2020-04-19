package controller;

import controller.mainController.MainController;
import element.Point2D;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

public class MouseMovement {

    private AnchorPane pane;
    private MainController c;
    private Line l;

    //getStartposition = posizione di partenza
    //da fare con optional

    //launch

    public MouseMovement(AnchorPane p){
        this.pane = p;
        //this.c = c;
        this.l = new Line();
        p.getChildren().add(l);
        this.l.setStartX(300);
        this.l.setStartX(150);

        pane.addEventHandler(MouseEvent.MOUSE_DRAGGED, e -> {
            this.l.setVisible(true);
            this.l.setEndX(e.getX());
            this.l.setEndY(e.getY());



        });


        pane.addEventHandler(MouseEvent.MOUSE_RELEASED, e -> {
            this.l.setVisible(false);
            //launch
        });

    }

}