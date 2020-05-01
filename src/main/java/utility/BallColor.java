package utility;

import javafx.scene.paint.Color;

public enum BallColor {

    RED(0, 165, "Rosso", Color.RED),
    BLUE(1, 315, "Blu", Color.BLUE),
    LIGHT_BLUE(2, 345, "Azzurro", Color.LIGHTBLUE),
    GREEN(3, 45, "Verde", Color.GREEN),
    LIGHT_GREEN(4, 80, "Verde chiaro", Color.LIGHTGREEN),
    AQUA_MARINE(5, 15, "Verde acqua", Color.SEAGREEN),
    DARK_PURPLE(6, 285, "Viola scuro", Color.PURPLE),
    PURPLE(7, 255, "Viola", Color.MEDIUMPURPLE),
    VIOLET(8, 220, "Violetto", Color.VIOLET),
    FUCSIA(9, 195, "Fucsia", Color.FUCHSIA),
    YELLOW(10, 105, "Giallo", Color.YELLOW),
    ORANGE(11, 135, "Arancione", Color.ORANGE),
    WHITE(12, 0, "Bianco", Color.WHITE);


    private int index;
    private int degree;
    private String name;
    private Color color;

    private BallColor(final int index, final int degree, final String name, final Color color){
        this.index = index;
        this.degree = degree;
        this.name = name;
        this.color = color;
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
            case 12:{
                return WHITE;
            }
        }
        throw new IllegalStateException();
    }

    public Color getColor(){
        return this.color;
    }

    public String getName(){
        return this.name;
    }

    public int getDegreeValue(){
        return this.degree;
    }

    public int getIndex(){
        return this.index;
    }

}
