package controller.mouseactions;

import element.Point2D;
import element.Point2DImpl;
import element.Vector2D;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.transform.Rotate;

public class ArrowImplVector implements Arrow {

    static final double LENGTHD = 450;
    static final double LENGTHF = 100;
    private final Line fixLine;
    private final Line dotLine;
    private final Polygon triangle;

    public ArrowImplVector() {
        super();
        this.fixLine = new Line();
        this.dotLine = new Line();
        this.triangle = new Polygon();

        this.visible(false);
        this.fixLine.setStrokeWidth(5);

        setColor(Color.WHITE);

        this.dotLine.setStrokeLineCap(StrokeLineCap.ROUND);
    }

    @Override
    public void setEnd(Vector2D v) {
        double distance = Math.sqrt(v.getXComponent() * v.getXComponent() + v.getYComponent() * v.getYComponent());
        if (distance != 0) {
            setEndDotLine(v, distance);
            setEndFixLine(v, distance);
            setEndTriangle(v.getDegreesAngle());
        }
    }

    @Override
    public void setStart(Point2D start) {
        setStartDotLine(start);
        setStartFixLine(start);
    }

    @Override
    public void visible(boolean b) {
        this.fixLine.setVisible(b);
        this.dotLine.setVisible(b);
        this.triangle.setVisible(b);
    }

    @Override
    public void add(Pane p) {
        p.getChildren().addAll(this.triangle, this.dotLine, this.fixLine);
    }

    @Override
    public void setColor(Color c) {
        if (!this.triangle.getFill().equals(c))
            this.fixLine.setStroke(c);
        this.dotLine.setStroke(c);
        this.triangle.setStroke(c);
        this.triangle.setFill(c);
    }

    private void setStartDotLine(Point2D p) {
        this.dotLine.setStartX(p.getX());
        this.dotLine.setStartY(p.getY());
    }

    private void setStartFixLine(Point2D p) {
        this.fixLine.setStartX(p.getX());
        this.fixLine.setStartY(p.getY());
    }

    private void setEndFixLine(Vector2D v, double distance) {
        Point2D fine = calcEndPoint(LENGTHF, v, distance);
        this.fixLine.setEndX(fine.getX());
        this.fixLine.setEndY(fine.getY());
    }

    private void setEndDotLine(Vector2D v, double distance) {
        Point2D fine = calcEndPoint(LENGTHD, v, distance);
        this.dotLine.getStrokeDashArray().setAll(2d, distance / 3);
        this.dotLine.setEndX(fine.getX());
        this.dotLine.setEndY(fine.getY());
    }

    private void setEndTriangle(double angle) {
        this.triangle.getPoints().setAll(this.fixLine.getEndX() + 8, this.fixLine.getEndY(), this.fixLine.getEndX() - 8, this.fixLine.getEndY(), this.fixLine.getEndX(), this.fixLine.getEndY() - 16);
        this.triangle.getTransforms().setAll(new Rotate(angle + 90, this.fixLine.getEndX(), this.fixLine.getEndY()));
    }

    private Point2D calcEndPoint(double length, Vector2D v, double distance) {
        double ratio = length / distance;
        return new Point2DImpl(this.dotLine.getStartX() + ratio * v.getXComponent(), this.dotLine.getStartY() + ratio * v.getYComponent());
    }

}



