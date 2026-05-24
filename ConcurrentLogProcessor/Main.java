import model.LogLevel;
import model.LogType;
import service.LogManager;

public class Main {

    public static void main(String[] args) {

        LogManager logManager = new LogManager(100, 3);

        Runnable producer1 = () -> {

            for (int i = 1; i <= 10; i++) {

                try {
                    logManager.log(
                            "Producer-1 Log " + i,
                            LogLevel.INFO,
                            LogType.CONSOLE);
                } catch (InterruptedException e) {

                    e.printStackTrace();
                }
            }
        };

        Runnable producer2 = () -> {

            for (int i = 1; i <= 10; i++) {

                try {
                    logManager.log(
                            "Producer-2 Error " + i,
                            LogLevel.ERROR,
                            LogType.ERROR);
                } catch (InterruptedException e) {

                    e.printStackTrace();
                }
            }
        };

        Thread t1 = new Thread(producer1);
        Thread t2 = new Thread(producer2);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        logManager.shutdown();
    }
}