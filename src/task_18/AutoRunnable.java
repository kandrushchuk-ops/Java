package task_18;

public class AutoRunnable implements Runnable {
    private String name;
    private String licensePlate;
    private long stopTime;

    public AutoRunnable(String name, String licensePlate, long stopTime) {
        this.name = name;
        this.licensePlate = licensePlate;
        this.stopTime = stopTime;
    }

    @Override
    public void run() {
        System.out.println(name + " (Runnable, гос. номер: " + licensePlate + ") начала движение.");

        for (int i = 1; i <= 5; i++) {
            System.out.println(name + " едет... (цикл " + i + ")");

            try {
                Thread.sleep(stopTime);
            } catch (InterruptedException e) {
                System.out.println(name + " была прервана.");
                Thread.currentThread().interrupt();
            }
        }
        System.out.println(name + " завершила движение.");
    }
}
