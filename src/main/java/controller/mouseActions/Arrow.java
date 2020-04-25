package controller.mouseActions;

import element.Point2D;
import javafx.scene.layout.Pane;

public interface Arrow  {

    public void setEnd(Point2D p);

    public void setStart(Point2D p);

    public void visible(boolean b);

    public Arrow self();

    public void Add(Pane p);

}
