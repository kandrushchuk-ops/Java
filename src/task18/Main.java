package task18;

public class Main {
    public static void main(String[] args) {
        // Лямбда для умножения
        Multiplication multiplication = (a, b) -> a * b;

        // Считаем 5 * 10
        int result = multiplication.multiplication(5, 10);
        System.out.println("5 * 10 = " + result);

        // Вызов через вспомогательный метод
        Integer fromMethod = mp1(multiplication);
        System.out.println("Результат из mp1 (1 * 2) = " + fromMethod);
    }

    public static Integer mp1(Multiplication multiplication) {
        return multiplication.multiplication(1, 2); // обязательно return
    }
}
