package task_18;


public class Car extends Thread {
    private String name;
    private String licensePlate;
    private long stopTime; // время остановки в миллисекундах


    public Car(String name, String licensePlate, long stopTime) {
        this.name = name;
        this.licensePlate = licensePlate;
        this.stopTime = stopTime;
    }


    @Override
    public void run() {
        System.out.println(name + " (гос. номер: " + licensePlate + ") начала движение.");


        for (int i = 1; i <= 5; i++) {
            System.out.println(name + " едет... (цикл " + i + ")");


            try {
                Thread.sleep(stopTime);
            } catch (InterruptedException e) {
                System.out.println(name + " была прервана.");
                Thread.currentThread().interrupt(); // Восстанавливаем статус прерывания
            }
        }

        System.out.println(name + " завершила движение.");
    }
}
