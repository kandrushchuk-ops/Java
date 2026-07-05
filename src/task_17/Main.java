package task_17;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {

    private static final String TEXT = "The Rostóvs knew everybody in Moscow. The old count had money enough that year, as all his estates had been remortgaged, and so Nicholas, acquiring a trotter of his own, very stylish riding breeches of the latest cut, such as no one else yet had in Moscow, and boots of the latest fashion, with extremely pointed toes and small silver spurs, passed his time very gaily. After a short period of adapting himself to the old conditions of life, Nicholas found it very pleasant to be at home again. He felt that he had grown up and matured very much. His despair at failing in a Scripture examination, his borrowing money from Gavríl to pay a sleigh driver, his kissing Sónya on the sly—he now recalled all this as childishness he had left immeasurably behind. Now he was a lieutenant of hussars, in a jacket laced with silver, and wearing the Cross of St. George, awarded to soldiers for bravery in action, and in the company of well-known, elderly, and respected racing men was training a trotter of his own for a race. He knew a lady on one of the boulevards whom he visited of an evening. He led the mazurka at the Arkhárovs’ ball, talked about the war with Field Marshal Kámenski, visited the English Club, and was on intimate terms with a colonel of forty to whom Denísov had introduced him.";

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        System.out.println("Рабочая папка проекта (user.dir): " + System.getProperty("user.dir"));
        System.out.println();


        // 1.1 Записать текст в файл по относительному пути
        writeTextRelativePath(TEXT);

        // 1.2 Записать текст в файл по абсолютному пути
        writeTextAbsolutePath(TEXT);

        // 1.3 Прочитать текст из файла по относительному пути
        String textFromRelative = readTextRelativePath();
        System.out.println("\n--- 1.3 Текст из относительного файла (text_relative.txt) ---");
        System.out.println(textFromRelative);

        // 1.4 Прочитать текст из файла по абсолютному пути
        String textFromAbsolute = readTextAbsolutePath();
        System.out.println("\n--- 1.4 Текст из абсолютного файла (text_absolute_auto.txt) ---");
        System.out.println(textFromAbsolute);



        // 2.1 Создать объект Car и выполнить сериализацию
        Car car = new Car("Toyota", 180, "Japan");
        serializeCar(car);
        System.out.println("\n2.1 Объект Car создан и сериализован: " + car);

        // 2.2 Выполнить десериализацию и вывести в консоль
        Car deserializedCar = deserializeCar();
        System.out.println("2.2 Десериализованный объект: " + deserializedCar);


        System.out.println("Объекты равны (equals): " + car.equals(deserializedCar));
    }

    // 1.1 Относительный путь
    private static void writeTextRelativePath(String text) throws IOException {
        Path relativePath = Paths.get("text_relative.txt");
        Files.writeString(relativePath, text);
        System.out.println("1.1 Текст записан в относительный файл: " + relativePath.toAbsolutePath());
    }

    // 1.2 Абсолютный путь )
    private static void writeTextAbsolutePath(String text) throws IOException {
        String projectDir = System.getProperty("user.dir");
        Path absolutePath = Paths.get(projectDir, "text_absolute_auto.txt");

        Files.writeString(absolutePath, text);
        System.out.println("1.2 Текст записан в абсолютный файл: " + absolutePath);
    }

    // 1.3 Чтение из относительного файла
    private static String readTextRelativePath() throws IOException {
        Path relativePath = Paths.get("text_relative.txt");

        if (!Files.exists(relativePath)) {
            throw new FileNotFoundException("Файл text_relative.txt не найден. Сначала выполните пункт 1.1!");
        }
        return Files.readString(relativePath);
    }

    // 1.4 Чтение из абсолютного файла
    private static String readTextAbsolutePath() throws IOException {
        String projectDir = System.getProperty("user.dir");
        Path absolutePath = Paths.get(projectDir, "text_absolute_auto.txt");

        if (!Files.exists(absolutePath)) {
            throw new FileNotFoundException("Файл text_absolute_auto.txt не найден. Сначала выполните пункт 1.2!");
        }
        return Files.readString(absolutePath);
    }

    // 2.1 Сериализация объекта Car
    private static void serializeCar(Car car) throws IOException {
        Path carFile = Paths.get("car.ser");
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(carFile.toFile()))) {
            oos.writeObject(car);
        }
        System.out.println("2.1 Объект сериализован в: " + carFile.toAbsolutePath());
    }

    // 2.2 Десериализация объекта Car
    private static Car deserializeCar() throws IOException, ClassNotFoundException {
        Path carFile = Paths.get("car.ser");

        if (!Files.exists(carFile)) {
            throw new FileNotFoundException("Файл car.ser не найден. Сначала выполните сериализацию!");
        }

        Car car;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(carFile.toFile()))) {
            car = (Car) ois.readObject();
        }
        return car;
    }
}
