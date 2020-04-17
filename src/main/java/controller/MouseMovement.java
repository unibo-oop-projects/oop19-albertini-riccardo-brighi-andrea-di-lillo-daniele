package controller;

import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class MouseMovement {

    private Pane pane;
/*
    //Creating the mouse event handler
    EventHandler<MouseEvent> eventHandler = new EventHandler<MouseEvent>() {
        @Override
        public void handle(MouseEvent mouseEvent) {
            mouseEvent.getX();
            mouseEvent.getY();

            System.out.println(mouseEvent.getX() + mouseEvent.getY());
        }
    };
*/

    public MouseMovement(Pane p){
        this.pane = p;

        pane.addEventHandler(MouseEvent.MOUSE_CLICKED, e -> mouseClick(e));

        pane.addEventHandler(MouseEvent.MOUSE_DRAGGED, e -> mouseClick(e));
    }


    public void mouseClick(MouseEvent e)
    {
        e.getX();
        e.getY();
        System.out.println(e.getX() + e.getY());
    }

}