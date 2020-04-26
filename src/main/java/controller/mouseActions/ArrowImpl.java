package controller.mouseActions;

import element.Point2D;
import element.Point2DImpl;
import element.Vector2D;
import javafx.scene.Group;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.transform.Rotate;
import javafx.scene.transform.Scale;

public class ArrowImpl extends Group implements Arrow {

    final double lengthF = 50;
    final double lengthD = 600;
    private Line fixed;
    private Line dotted;
    private Polygon end;

    public ArrowImpl(Point2D start) {
        this.fixed = new Line();
        this.dotted = new Line();
        this.end = new Polygon();

        this.visible(false);
        this.fixed.setStroke(Color.WHITE);
        this.dotted.setStroke(Color.WHITE);
        this.end.setStroke(Color.WHITE);
        this.end.setFill(Color.WHITE);
        this.fixed.setStrokeWidth(5);
        this.dotted.setStrokeLineCap(StrokeLineCap.ROUND);
        this.fixed.setStartX(start.getX());
        this.fixed.setStartY(start.getY());
        this.dotted.setStartX(start.getX());
        this.dotted.setStartY(start.getY());
    }

    @Override
    public void setEnd(Vector2D v) {
        double distance = Math.sqrt(v.getXComponent() * v.getXComponent() + v.getYComponent() * v.getYComponent());
        setEndDotted(v, distance);
        setEndFixed(v, distance);
        setEnd(v.getDegreesAngle());
    }

    @Override
    public void setStart(Point2D p) {
        setStartDotted(p);
        setStartFixed(p);
    }

    @Override
    public void visible(boolean b) {
        this.fixed.setVisible(b);
        this.dotted.setVisible(b);
        this.end.setVisible(b);
    }

    @Override
    public void Add(Pane p) {
        p.getChildren().addAll(this.end, this.dotted, this.fixed);
    }

    private void setEndDotted(Vector2D v, double distance) {
        Point2D fine = calcEndPoint(lengthD, v, distance);
        this.dotted.setEndX(fine.getX());
        this.dotted.setEndY(fine.getY());
    }

    private void setStartDotted(Point2D p) {
        this.dotted.setStartX(p.getX());
        this.dotted.setStartY(p.getY());
    }

    private void setStartFixed(Point2D p) {
        this.fixed.setStartX(p.getX());
        this.fixed.setStartY(p.getY());
    }

    private void setEndFixed(Vector2D v, double distance) {
        Point2D fine = calcEndPoint(lengthF, v, distance);
        this.dotted.getStrokeDashArray().setAll(2d, distance / 3);
        this.fixed.setEndX(fine.getX());
        this.fixed.setEndY(fine.getY());
    }

    private void setEnd(double angle) {
        this.end.getPoints().setAll(this.fixed.getEndX() + 4, this.fixed.getEndY(), this.fixed.getEndX() - 4, this.fixed.getEndY(), this.fixed.getEndX(), this.fixed.getEndY() - 8);
        this.end.getTransforms().setAll(new Rotate(angle + 90, this.fixed.getEndX(), this.fixed.getEndY()));
    }

    private Point2D calcEndPoint(double length, Vector2D v, double distance) {
        double ratio = length / distance;
        return new Point2DImpl(this.dotted.getStartX() + ratio * v.getXComponent(), this.dotted.getStartY() + ratio * v.getYComponent());
    }
}



