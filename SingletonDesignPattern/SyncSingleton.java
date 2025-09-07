package SingletonDesignPattern;

public class SyncSingleton {
    private static SyncSingleton instance = null;

    private SyncSingleton() {
    }

    public static synchronized SyncSingleton getInstance() {
        if (instance == null) {

            //Problem : If 2 threads reach here at the same time, there is a 
            //chance of getting multiple Instance;
            instance = new SyncSingleton();
        }

        return instance;
    }

}