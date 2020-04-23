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
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

public class MouseMovement {

    private Pane pane;
    private MainController c;
    private Line l;

    //getStartposition = posizione di partenza
    //da fare con optional

    //launch

    public MouseMovement(Pane p, MainController c){
        this.pane = p;
        this.c = c;
        this.l = new Line();
        this.l.setVisible(false);
        this.l.setStroke(Color.WHITE);
        p.getChildren().add(l);
        this.l.setStartX(150);
        this.l.setStartY(410);

        //riga tratteggiata
        this.l.getStrokeDashArray().addAll(2d,20d);

        pane.addEventHandler(MouseEvent.MOUSE_DRAGGED, e -> {
            this.l.setEndX(e.getX());
            this.l.setEndY(e.getY());

        });

        pane.addEventHandler(MouseEvent.MOUSE_PRESSED, e -> {
            //check if possible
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