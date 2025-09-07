package StrategyDesignPattern;

public class WorkerRobot extends Robot {

    public void projection() {
        System.out.println("Worker RObot Projection is done");
    }

    public WorkerRobot(WalkableRobot w, TalkableRobot t, FlyableRobot f){
        super(w, t, f);

    }
    
}
