package controller.mouseActions;

import controller.mainController.MainController;
import element.Point2D;
import element.Point2DImpl;
import element.Vector2D;
import element.Vector2DImpl;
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
    private Point2D launchP;

    //getStartposition = posizione di partenza
    //da fare con optional

    //launch

    public MouseMovement(Pane p, MainController c) {
        this.pane = p;
        this.c = c;

        launchP = this.c.getStartPosition().get();

        this.a = new ArrowImpl(launchP);
        this.a.Add(this.pane);

        pane.addEventHandler(MouseEvent.MOUSE_DRAGGED, e -> {
            this.a.visible(true);
            end = new Point2DImpl(e.getX(), e.getY());
            this.a.setEnd(start.subtraction(end));

        });

        pane.addEventHandler(MouseEvent.MOUSE_PRESSED, e -> {
            //check if possible
            launchP = this.c.getStartPosition().get();
            this.a.setStart(launchP);
            start = new Point2DImpl(e.getX(), e.getY());
        });

        pane.addEventHandler(MouseEvent.MOUSE_RELEASED, e -> {
            this.a.visible(false);
            this.end = new Point2DImpl(e.getX(), e.getY());
            this.c.setPositionLaunch(end.subtraction(start));
        });
    }

    private boolean launcheable(OptionalDouble d) {
        return d.isPresent();
    }

}