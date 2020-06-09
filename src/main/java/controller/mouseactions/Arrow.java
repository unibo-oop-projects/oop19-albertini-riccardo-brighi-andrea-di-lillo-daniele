package controller.mouseActions;

import element.Point2D;
import element.Vector2D;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public interface Arrow  {

    void setEnd(Vector2D v);

    void setStart(Point2D p);

    void visible(boolean b);

    void Add(Pane p);

    void setColor(Color c);

}
