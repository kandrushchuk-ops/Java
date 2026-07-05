package task_20;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {
        int taskCount = 10;
        int poolSize = 3;

        ExecutorService executor = Executors.newFixedThreadPool(poolSize);
        List<Future<List<String>>> futures = new ArrayList<>();

        System.out.println("=== ЗАПУСК ПУЛА ИЗ " + poolSize + " ПОТОКОВ ===");
        System.out.println("Планируется выполнить " + taskCount + " задач параллельно.\n");

        // 1. Отправляем задачи в пул
        for (int i = 0; i < taskCount; i++) {
            Callable<List<String>> task = new FileGeneratorTask();
            Future<List<String>> future = executor.submit(task);
            futures.add(future);
        }

        // 2. Собираем результаты

        for (int i = 0; i < futures.size(); i++) {
            try {
                Future<List<String>> future = futures.get(i);


                List<String> result = future.get();

                System.out.println("\n[MAIN] Задача #" + (i + 1) + " завершена.");
                System.out.println("[MAIN] Получено имен файлов: " + result.size() + " шт.");


            } catch (InterruptedException e) {
                System.out.println("Программа была прервана.");
                Thread.currentThread().interrupt();
            } catch (ExecutionException e) {
                System.out.println("Ошибка при выполнении задачи: " + e.getCause().getMessage());
            }
        }


        executor.shutdown();
        System.out.println("\n=== ВСЕ ЗАДАЧИ ВЫПОЛНЕНЫ. ПУЛ ЗАКРЫТ ===");
    }
}
