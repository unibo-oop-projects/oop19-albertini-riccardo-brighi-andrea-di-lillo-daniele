package controller;

import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

public class MouseMovement {

/*
    //Creating the mouse event handler
    EventHandler<MouseEvent> eventHandler = new EventHandler<MouseEvent>() {
        @Override
        public void handle(MouseEvent mouseEvent) {
            mouseEvent.getX();
            mouseEvent.getY();
            mouseEvent.MOUSE_DRAGGED
            System.out.println(mouseEvent.getX() + mouseEvent.getY());
        }
    };

    stage.addEventHandler(MouseMovement.MOUSE_CLICKED, e -> mouseclick(e));

    stage.addEventHandler(MouseMovement.MOUSE_DRAGGED, e -> mouseclick(e));
*/
    public void mouseclick(MouseEvent e)
    {
        e.getX();
        e.getY();
        System.out.println(e.getX() + e.getY());
    }

}