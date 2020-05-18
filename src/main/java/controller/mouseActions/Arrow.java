package controller.mouseActions;

import element.Point2D;
import element.Vector2D;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public interface Arrow  {

    public void setEnd(Vector2D v);

    public void setStart(Point2D p);

    public void visible(boolean b);

    public void Add(Pane p);

    public void setColor(Color c);

}
