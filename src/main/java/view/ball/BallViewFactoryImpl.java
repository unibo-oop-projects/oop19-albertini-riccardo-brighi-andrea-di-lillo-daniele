package view.ball;

import element.Point2D;
import javafx.scene.paint.Color;
import utility.BallColor;

public class BallViewFactoryImpl implements BallViewFactory {

    @Override
    public final BallViewCircle standardBalls(final Point2D position, final double radius, final BallColor color) {
        Color paint;
        switch (color) {
            case RED:
                paint = Color.RED;
                break;
            case BLUE:
                paint = Color.BLUE;
                break;
            case YELLOW:
                paint = Color.YELLOW;
                break;
            case GREEN:
                paint = Color.GREEN;
                break;
            case FUCSIA:
                paint = Color.FUCHSIA;
                break;
            case ORANGE:
                paint = Color.ORANGE;
                break;
            case PURPLE:
                paint = Color.PURPLE;
                break;
            case VIOLET:
                paint = Color.VIOLET;
                break;
            case LIGHT_BLUE:
                paint = Color.LIGHTBLUE;
                break;
            case AQUA_MARINE:
                paint = Color.AQUAMARINE;
                break;
            case DARK_PURPLE:
                paint = Color.DARKVIOLET;
                break;
            case LIGHT_GREEN:
                paint = Color.LIGHTGREEN;
                break;
            default:
                throw new IllegalArgumentException();
        }
        return new BallViewCircle(position, radius, paint);
    }
}
