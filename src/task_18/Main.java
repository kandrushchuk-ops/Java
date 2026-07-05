package task_18;


public class Main {
    public static void main(String[] args) {
        // Пункт 1.1: Создаем два потока (две машины)
        // Машина 1: останавливается на 1000 мс (1 сек)
        Car car1 = new Car("Машина 1", "A001AA", 1000);
        // Машина 2: останавливается на 500 мс (0.5 сек)
        Car car2 = new Car("Машина 2", "B002BB", 500);



        System.out.println("--- Запуск Машины 1 (она едет одна) ---");
        car1.start();

        try {
            car1.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("--- Машина 1 закончила. Запускаем Машину 2 и Машину 3 ---");


        car2.start();


        Car car3 = new Car("Машина 3", "C003CC", 700);
        car3.start();


        try {
            car2.join();
            car3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Все машины завершили работу.");
    }
}

