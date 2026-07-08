package task_20;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Callable;

public class FileGeneratorTask implements Callable<List<String>> {

    private final int filesCount = 1;
    private final Random random = new Random();
    private final String baseDir = "generated_files";

    @Override
    public List<String> call() throws Exception {
        File dir = new File(baseDir);

        if (!dir.exists()) {
            dir.mkdirs();
        }

        List<String> createdFiles = new ArrayList<>();
        String threadName = Thread.currentThread().getName();

        System.out.println("[" + threadName + "] Начинаю работу: создаю файлы...");

        for (int i = 0; i < filesCount; i++) {

            String fileName = "task_" + random.nextInt(10000) + "_" + System.nanoTime() + ".txt";
            File file = new File(dir, fileName);

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                for (int j = 0; j < 10; j++) {
                    writer.write("Строка номер " + j + " в файле " + fileName + "\n");
                }
            }

            createdFiles.add(fileName);
            System.out.println("[" + threadName + "] Создан файл: " + fileName);
        }


        int sleepTime = 1000 + random.nextInt(2001);
        System.out.println("[" + threadName + "] Засыпаю на " + sleepTime + " мс...");
        Thread.sleep(sleepTime);
        System.out.println("[" + threadName + "] Проснулся и завершаю задачу.");

        return createdFiles;
    }
}
