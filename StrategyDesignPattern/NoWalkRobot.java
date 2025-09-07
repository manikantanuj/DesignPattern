package StrategyDesignPattern;

public class NoWalkRobot implements WalkableRobot{

    @Override
    public void walk() {
        System.out.println("I am a No walk Robot");
    }
    
}
