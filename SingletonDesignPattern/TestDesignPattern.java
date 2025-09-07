package SingletonDesignPattern;

public class TestDesignPattern extends Thread {

    public static void main(String[] args) {
      SyncSingleton obj =  SyncSingleton.getInstance();
      System.out.println("Object created by "+Thread.currentThread().getName() + "is" +obj);

      TestDesignPattern t1 = new TestDesignPattern();
      t1.start();

      TestDesignPattern t3 = new TestDesignPattern();
      t3.start();
      TestDesignPattern t2 = new TestDesignPattern();
      t2.start();
    }

    public void run() {
        //  TestDesignPattern t2 = new TestDesignPattern();
        //  t2.start();
        SyncSingleton obj =  SyncSingleton.getInstance();
        System.out.println("Object created by "+Thread.currentThread().getName() + "is" +obj);
        System.out.println("I am started");
    }
    
}
