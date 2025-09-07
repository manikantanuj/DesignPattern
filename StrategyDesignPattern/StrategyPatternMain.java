package StrategyDesignPattern;

public class StrategyPatternMain {
    
    public static void main(String[] args) {
         Robot robot1 = new CompanionRobot(new NormalWalkRobot(), new NormalTalkRobot(), new NormalFlyRobot());
         robot1.talk();
         robot1.fly();
         robot1.walk();


         Robot robot2 = new CompanionRobot(new NoWalkRobot(), new NormalTalkRobot(), new NormalFlyRobot());
         robot2.talk();
         robot2.fly();
         robot2.walk();
    }

}
