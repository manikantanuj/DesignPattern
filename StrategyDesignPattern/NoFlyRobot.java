package StrategyDesignPattern;

public class NoFlyRobot implements FlyableRobot{

    @Override
    public void fly() {
        System.out.println("I am a NO fly Robot");
    }
    
}
