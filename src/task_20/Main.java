package task_20;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws InterruptedException, ExecutionException {

        ExecutorService executor = Executors.newFixedThreadPool(10);

        List<Callable<List<String>>> tasks = new ArrayList<>();


        for (int i = 0; i < 10; i++) {
            Callable<List<String>> task = new FileGeneratorTask();
            tasks.add(task);
        }

        System.out.println("Отправляем 10 задач на выполнение...");


        List<Future<List<String>>> futures = executor.invokeAll(tasks);


        List<String> allCreatedFiles = new ArrayList<>();
        for (Future<List<String>> future : futures) {
            List<String> result = future.get();
            allCreatedFiles.addAll(result);
        }

        System.out.println("Все задачи завершены!");
        System.out.println("Всего создано файлов: " + allCreatedFiles.size());
        System.out.println("Список файлов: " + allCreatedFiles);

        executor.shutdown();
    }
}
