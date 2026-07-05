package task17;

import java.util.List;

import static java.awt.image.ImageObserver.ERROR;

public class AvgNumbers extends Thread {
    double number;
    List<Integer> numbers;

    public AvgNumbers(List<Integer> numbers) {
        this.numbers = numbers;
    }

    @Override
    public void run() {
        avg();
    }

    int sum = 0;

    public void avg() {


        for (Integer i : numbers) {
            String str = Thread.currentThread().getName();
            System.out.println("Поток" + str + "стартовал");
            try {
                System.out.println("Поток" + str + "работает");
                Thread.sleep(1000);
                sum += i;
            } catch (InterruptedException e) {
                throw new RuntimeException("ERROR");
            }
        }
        if (numbers.size() != 0) {
            System.out.println(sum / numbers.size());
        }

    }
}
