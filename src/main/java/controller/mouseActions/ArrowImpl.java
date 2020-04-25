package controller.mouseActions;

import element.Point2D;
import javafx.scene.Group;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.transform.Rotate;

public class ArrowImpl extends Group implements Arrow {

    final double lenght = 4;
    private Line fixed;
    private Line dotted;
    private Polygon end;

    /*
    triangle = new Polygon(getEndX(), getEndY(), getEndX() - 16, getEndY() + 8, getEndX() - 16, getEndY() - 8);
    var rotate = new Rotate(0,0,0,1,Rotate.Z_AXIS);
    triangle.getTransforms().add(rotate);
*/

    public ArrowImpl(Point2D start) {
        this.fixed = new Line();
        this.dotted = new Line();
        //this.end = new Polygon();

        this.visible(false);

        this.fixed.setStroke(Color.WHITE);
        this.dotted.setStroke(Color.WHITE);
        this.end.setStroke(Color.WHITE);

        this.fixed.setStrokeWidth(3);

        this.dotted.getStrokeDashArray().addAll(2d, 20d);
        this.dotted.setStrokeLineCap(StrokeLineCap.ROUND);

        this.fixed.setStartX(start.getX());
        this.fixed.setStartY(start.getY());
        this.dotted.setStartX(start.getX());
        this.dotted.setStartY(start.getY());

    }

    @Override
    public void setEnd(Point2D p) {
        setEndDotted(p);
        setEndfixed(p);

    }

    @Override
    public void setStart(Point2D p) {
        setStartDotted(p);
        setStartfixed(p);
    }

    @Override
    public void visible(boolean b) {
        this.fixed.setVisible(b);
        this.dotted.setVisible(b);
        //this.end.setVisible(b);
    }

    @Override
    public Arrow self() {
        return this;
    }

    @Override
    public void Add(Pane p) {
        p.getChildren().addAll(this.end, this.dotted, this.fixed);
    }

    private void setEndDotted(Point2D p) {
        this.dotted.setEndX(p.getX());
        this.dotted.setEndY(p.getY());
    }

    private void setStartDotted(Point2D p) {
        this.fixed.setStartX(p.getX());
        this.fixed.setStartY(p.getY());
    }

    private void setStartfixed(Point2D p) {
        this.fixed.setStartX(p.getX());
        this.fixed.setStartY(p.getY());
    }

    private void setEndfixed(Point2D p) {
        //double d = ((this.lenght - p.getY()) * (this.fixed.getStartX() - p.getX())) / (this.fixed.getStartY() - p.getY()) + p.getX();
        //this.fixed.setEndX(d);
        //this.fixed.setEndY(this.lenght);
        this.fixed.setEndX(p.getX());
        this.fixed.setEndY(p.getY());
        this.fixed.setScaleX(3);

    }

    private void setEnd() {
        this.end = new Polygon(this.fixed.getEndX(), this.fixed.getEndY(), this.fixed.getEndX() - 16, this.fixed.getEndY() + 8, this.fixed.getEndX() - 16, this.fixed.getEndY() - 8);
        this.end.getTransforms().add(new Rotate(0, 0, 0, 1, Rotate.Z_AXIS));

    }
}
