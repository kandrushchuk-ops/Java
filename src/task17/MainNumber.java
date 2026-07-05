package task17;

import java.util.List;

public class MainNumber {
    public static void main(String[] args) {
        List<Integer> numbers1 = List.of(1, 2, 3, 4, 5);
        AvgNumbers number1 = new AvgNumbers(numbers1);
        number1.setName("Thread1");
        List<Integer> numbers2 = List.of(1, 7, 3, 8, 5);
//        AvgNumbers number2 = new AvgNumbers(numbers2);
//        number2.setName("Thread2");
//        List<Integer> numbers3 = List.of(9, 2, 4, 4, 5);
//        AvgNumbers number3 = new AvgNumbers(numbers3);
//        number3.setName("Thread3");
//        List<Integer> numbers4 = List.of(8, 2, 3, 4, 5);
//        AvgNumbers number4 = new AvgNumbers(numbers4);
//        number4.setName("Thread4");
//        List<Integer> numbers5 = List.of(1, 9, 3, 2, 5);
//        AvgNumbers number5 = new AvgNumbers(numbers5);
//        number5.setName("Thread5");
//        number1.start();
//        number2.start();
//        number3.start();
//        number4.start();
//        number5.start();
//    }
//}
        AvgWithR avg1 = new AvgWithR(numbers1);
        Thread t1 = new Thread(avg1);
        AvgWithR avg2 = new AvgWithR(numbers1);
        Thread t2 = new Thread(avg1);
        t1.start();
        t2.start();

    }
}