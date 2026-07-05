package task17;

import java.util.List;

public class AvgWithR implements Runnable {

    private final List<Integer> numbers;

    public AvgWithR(List<Integer> numbers) {
        this.numbers = numbers;
    }

    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();
        System.out.println("Поток " + threadName + " стартовал");

        int sum = 0;
        for (Integer i : numbers) {
            try {
                System.out.println("Поток " + threadName + " работает, обрабатывает число: " + i);
                Thread.sleep(100); // уменьшил до 100 мс, чтобы тест не висел по секунде на каждое число
                sum += i;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); // правильная обработка прерывания
                System.err.println("Поток " + threadName + " был прерван");
                return;
            }
        }

        if (!numbers.isEmpty()) {
            double average = (double) sum / numbers.size();
            System.out.println("Поток " + threadName + " завершил работу. Среднее арифметическое = " + average);
        } else {
            System.out.println("Поток " + threadName + ". Коллекция пуста, среднее не вычисляется.");
        }
    }
}
