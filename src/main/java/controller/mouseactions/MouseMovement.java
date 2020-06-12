package controller.mouseactions;

import controller.mainController.MainController;
import element.Point2D;
import element.Point2DImpl;
import element.Vector2D;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

//TODO CLASSE STATICA?

public class MouseMovement {

    private static final double ANGLEADJUSTMENT = -180;
    private final ArrowImplVector arrow;
    private Point2D start;
    private Point2D end;
    private boolean launcheable;

    public MouseMovement(final Pane pane, final MainController c) {

        this.arrow = new ArrowImplVector();
        pane.getChildren().add(this.arrow);

        pane.addEventHandler(MouseEvent.MOUSE_DRAGGED, e -> {
            if (launcheable) {
                this.arrow.setVisible(true);
                this.end = new Point2DImpl(e.getX(), e.getY());
                Vector2D v = start.subtraction(end);
                this.arrow.setEnd(v);
                if (c.getMinusAngleDegrees() < v.getDegreesAngle()
                        && (ANGLEADJUSTMENT + (-c.getMinusAngleDegrees()) > v.getDegreesAngle())) {
                    this.arrow.setColor(Color.WHITE);
                } else {
                    this.arrow.setColor(Color.RED);
                }
            }
        });

        pane.addEventHandler(MouseEvent.MOUSE_PRESSED, e -> {
            launcheable = c.getStartPosition().isPresent();
            if (launcheable) {
                this.arrow.setStart(c.getStartPosition().get());
                this.start = new Point2DImpl(e.getX(), e.getY());
            }
        });

        pane.addEventHandler(MouseEvent.MOUSE_RELEASED, e -> {
            if (launcheable) {
                this.arrow.setVisible(false);
                this.end = new Point2DImpl(e.getX(), e.getY());
                c.setPositionLaunch(start.subtraction(end));
            }
        });
    }
}