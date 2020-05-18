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
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

import java.util.Optional;

public class MouseMovement {

    private Pane pane;
    private MainController c;
    private Arrow a;
    private Point2D start;
    private Point2D end;
    private boolean launcheable;

    public MouseMovement(Pane p, MainController c) {
        this.pane = p;
        this.c = c;
        this.a = new ArrowImpl();
        this.a.Add(this.pane);

        pane.addEventHandler(MouseEvent.MOUSE_DRAGGED, e -> {
            if (launcheable) {
                this.a.visible(true);
                this.end = new Point2DImpl(e.getX(), e.getY());
                Vector2D v = start.subtraction(end);
                this.a.setEnd(v);
                if(this.c.getMinusAngleDegrees() < v.getDegreesAngle() && ( -180 + ( -1* this.c.getMinusAngleDegrees()) > v.getDegreesAngle())){
                    this.a.setColor(Color.WHITE);
                }
                else{
                    this.a.setColor(Color.RED);
                }
            }
        });

        pane.addEventHandler(MouseEvent.MOUSE_PRESSED, e -> {
            launcheable = this.c.getStartPosition().isPresent();
            if (launcheable) {
                this.a.setStart(this.c.getStartPosition().get());
                this.start = new Point2DImpl(e.getX(), e.getY());
            }
        });

        pane.addEventHandler(MouseEvent.MOUSE_RELEASED, e -> {
            if (launcheable) {
                this.a.visible(false);
                this.end = new Point2DImpl(e.getX(), e.getY());
                this.c.setPositionLaunch(start.subtraction(end));
            }
        });
    }
}