package controller.mouseactions;

import controller.mainController.MainController;
import element.Point2D;
import element.Point2DImpl;
import element.Vector2D;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;


public class MouseMovement {

    private final Arrow a;
    private Point2D start;
    private Point2D end;
    private boolean launcheable;

    public MouseMovement(final Pane pane, final MainController c) {
        this.a = new ArrowImplVector();
        this.a.add(pane);

        pane.addEventHandler(MouseEvent.MOUSE_DRAGGED, e -> {
            if (launcheable) {
                this.a.visible(true);
                this.end = new Point2DImpl(e.getX(), e.getY());
                Vector2D v = start.subtraction(end);
                this.a.setEnd(v);
                if (c.getMinusAngleDegrees() < v.getDegreesAngle()
                        && (-180 + (-1 * c.getMinusAngleDegrees()) > v.getDegreesAngle())) {
                    this.a.setColor(Color.WHITE);
                } else {
                    this.a.setColor(Color.RED);
                }
            }
        });

        pane.addEventHandler(MouseEvent.MOUSE_PRESSED, e -> {
            launcheable = c.getStartPosition().isPresent();
            if (launcheable) {
                this.a.setStart(c.getStartPosition().get());
                this.start = new Point2DImpl(e.getX(), e.getY());
            }
        });

        pane.addEventHandler(MouseEvent.MOUSE_RELEASED, e -> {
            if (launcheable) {
                this.a.visible(false);
                this.end = new Point2DImpl(e.getX(), e.getY());
                c.setPositionLaunch(start.subtraction(end));
            }
        });
    }
}