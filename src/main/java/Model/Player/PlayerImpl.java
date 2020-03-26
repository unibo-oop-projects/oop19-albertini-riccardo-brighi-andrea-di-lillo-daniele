package Model.Player;

import java.io.Serializable;

public class PlayerImpl implements Serializable {

    private static final long serialVersionUID = 2L;
    private int bestScore;

    public PlayerImpl(int bestScore){
        this.bestScore = bestScore;
    }

    public int getBestScore(){
        return bestScore;
    }

}
