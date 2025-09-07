package StrategyDesignPattern;

public class NoTalkRobot implements TalkableRobot{

    @Override
    public void talk() {
        System.out.println("I am a NO Talk Robot");
    }
    
}
