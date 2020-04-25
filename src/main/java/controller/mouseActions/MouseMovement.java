package controller.mouseActions;

import controller.mainController.MainController;
import element.Point2D;
import element.Point2DImpl;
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


import java.util.OptionalDouble;

public class MouseMovement {

    private Pane pane;
    private MainController c;
    private Arrow a;
    private Point2D start;
    private Point2D end;

    //getStartposition = posizione di partenza
    //da fare con optional

    //launch

    public MouseMovement(Pane p, MainController c) {
        this.pane = p;
        this.c = c;

        //rendere getInitialPositionLaunch = c.getStartPosition()
        //start = new Point2DImpl(c.getInitialPositionLaunch().getX(), c.getInitialPositionLaunch().getY());

        //end = new Point2DImpl(c.getInitialPositionLaunch().getX(), c.getInitialPositionLaunch().getY());

        start = new Point2DImpl(150,300);
        end = new Point2DImpl(150,300);

        this.a = new ArrowImpl(start);
        this.a.Add(this.pane);


        pane.addEventHandler(MouseEvent.MOUSE_DRAGGED, e -> {
            this.a.setEnd(new Point2DImpl(e.getX(),e.getY()));

        });

        pane.addEventHandler(MouseEvent.MOUSE_PRESSED, e -> {
            //check if possible
            this.a.visible(true);
            end = new Point2DImpl(e.getX(), e.getY());
            this.a.setStart(end);
        });

        pane.addEventHandler(MouseEvent.MOUSE_RELEASED, e -> {
            this.a.visible(false);
            this.end = new Point2DImpl(e.getX(), e.getY());


        });
    }

    private boolean launcheable(OptionalDouble d) {
        return d.isPresent();
    }

}