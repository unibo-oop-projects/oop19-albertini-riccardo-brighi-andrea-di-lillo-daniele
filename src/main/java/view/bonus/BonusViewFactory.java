package view.bonus;

import element.Point2D;
import javafx.scene.shape.Circle;
import model.bonusblock.BonusBlock;

public interface BonusViewFactory {

    Circle bonusBlock(Point2D position, double radius, String img, BonusBlock block);
}
