package controller;

import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;

public class MouseMovement {

    private Scene s;
    //Creating the mouse event handler
    EventHandler<MouseEvent> eventHandler = new EventHandler<MouseEvent>() {
        @Override
        public void handle(MouseEvent mouseEvent) {
            mouseEvent.getX();
            mouseEvent.getY();
            System.out.println(mouseEvent.getX() + mouseEvent.getY());
        }
    };

    //scena passata in input? dalla pagina
    /*
    Scene.setOnMousePressed(new EventHandler() {
        public void handle (MouseEvent mouseevent) {
            System.out.println("X: " + mouseEvent.getX() + " Y: " + mouseEvent.getY());
        }
    });
    */

}