package controller.mouseactions;

import controller.mainController.MainController;
import element.Point2D;
import element.Point2DImpl;
import element.Vector2D;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class MouseMovement {

    private static final double ANGLEADJUSTMENT = -180;

    private final MainController mainController;
    private final Pane pane;
    private final Arrow<Point2D, Vector2D> arrow;
    private Point2D start;
    private Point2D end;
    private boolean launcheable;

    public MouseMovement(final Pane pane, final MainController c) {
        this.mainController = c;
        this.arrow = new ArrowImplVector();
        this.pane = pane;
        this.pane.getChildren().addAll(this.arrow.getChildren());
    }

    /**
     * Add all the EventHandler to the panel passed in Input.
     */
    public void addAllEvent() {
        addMouseEventPress();
        addMouseEventDragged();
        addMouseEventRelease();
    }

    private void addMouseEventPress() {
        this.pane.addEventHandler(MouseEvent.MOUSE_PRESSED, e -> {
            launcheable = this.mainController.getStartPosition().isPresent();
            if (launcheable) {
                this.arrow.setStart(this.mainController.getStartPosition().get());
                this.start = new Point2DImpl(e.getX(), e.getY());
            }
        });
    }

    private void addMouseEventDragged() {
        this.pane.addEventHandler(MouseEvent.MOUSE_DRAGGED, e -> {
            if (launcheable) {
                this.arrow.setVisible(true);
                this.end = new Point2DImpl(e.getX(), e.getY());
                final Vector2D v = start.subtraction(end);
                this.arrow.setEnd(v);
                if (mainController.getMinusAngleDegrees() < v.getDegreesAngle() && ANGLEADJUSTMENT + (-(mainController.getMinusAngleDegrees())) > v.getDegreesAngle()) {
                    this.arrow.setColor(Color.WHITE);
                } else {
                    this.arrow.setColor(Color.RED);
                }
            }
        });
    }

    private void addMouseEventRelease() {
        this.pane.addEventHandler(MouseEvent.MOUSE_RELEASED, mouseEvent -> {
            if (launcheable) {
                this.arrow.setVisible(false);
                this.end = new Point2DImpl(mouseEvent.getX(), mouseEvent.getY());
                mainController.setPositionLaunch(start.subtraction(end));
            }
        });
    }
}
