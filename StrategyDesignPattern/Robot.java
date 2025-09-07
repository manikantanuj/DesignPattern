package StrategyDesignPattern;

public abstract class Robot {

    WalkableRobot walk;
    TalkableRobot talk;
    FlyableRobot fly;
    public abstract void projection();

    public Robot(WalkableRobot walk, TalkableRobot talk, FlyableRobot fly) {

        this.walk = walk;
        this.talk = talk;
        this.fly = fly;

    }

    public void walk() {
        walk.walk();
    }

    public void talk() {
        talk.talk();
    }

    public void fly(){
        fly.fly();
    }


}
