package controllers.Ball.BallMovement;

import controllers.Ball.PauseThread;

public abstract class BallsAgentThread extends PauseThread implements BallsAgent{

    @Override
    public void move() {
        this.start();
    }
}
