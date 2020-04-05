package utility;

import controller.fortuneWheelController;
import javafx.util.Pair;

public enum BallColor {

    RED(0, 165, "Rosso"),
    BLUE(1, 315, "Blu"),
    LIGHT_BLUE(2, 345, "Azzurro"),
    GREEN(3, 45, "Verde"),
    LIGHT_GREEN(4, 80, "Verde chiaro"),
    AQUA_MARINE(5, 15, "Verde acqua"),
    DARK_PURPLE(6, 285, "Viola scuro"),
    PURPLE(7, 255, "Viola"),
    VIOLET(8, 220, "Violetto"),
    FUCSIA(9, 195, "Fucsia"),
    YELLOW(10, 105, "Giallo"),
    ORANGE(11, 135, "Arancione");

    private int index;
    private int degree;
    private String name;

    private BallColor(final int index, final int degree, final String name){
        this.index = index;
        this.degree = degree;
        this.name = name;
    }

    public static BallColor getColorByIndex(final int index){
        switch (index){
            case 0:{
                return RED;
            }
            case 1:{
                return BLUE;
            }
            case 2:{
                return LIGHT_BLUE;
            }
            case 3:{
                return GREEN;
            }
            case 4:{
                return LIGHT_GREEN;
            }
            case 5:{
                return AQUA_MARINE;
            }
            case 6:{
                return DARK_PURPLE;
            }
            case 7:{
                return PURPLE;
            }
            case 8:{
                return VIOLET;
            }
            case 9:{
                return FUCSIA;
            }
            case 10:{
                return YELLOW;
            }
            case 11:{
                return ORANGE;
            }
        }
        throw new IllegalStateException();
    }

    public String getName(){
        return this.name;
    }

    public int getDegreeValue(){
        return this.degree;
    }

}
