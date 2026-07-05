//import java.util.Arrays;
//import java.util.List;
//import java.util.Optional;
//import java.util.Comparator;
//
//public class Main {
//    public static void main(String[] args) throws NoMatchingCarException {
//        // 1.1 Создать коллекцию из авто
//        List<Auto> cars = Arrays.asList(
//                new Auto(1, "Toyota", 30000, 2020, 180, 15000),
//                new Auto(2, "BMW", 75000, 2018, 250, 22000),
//                new Auto(3, "Ford", 120000, 2015, 190, 11000),
//                new Auto(4, "Audi", 60000, 2019, 240, 19000),
//                new Auto(5, "Kia", 45000, 2021, 175, 14000),
//                new Auto(6, "Mercedes", 85000, 2017, 230, 21000)
//        );
//
//        System.out.println("=== 1.2 Самая быстрая машина ===");
//        cars.stream()
//                .max(Comparator.comparingInt(Auto::getMaxSpeed))
//                .ifPresent(System.out::println);
//
//        System.out.println("\n=== 1.3 Самая медленная машина ===");
//        cars.stream()
//                .min(Comparator.comparingInt(Auto::getMaxSpeed))
//                .ifPresent(System.out::println);
//
//        System.out.println("\n=== 1.4 Самая старая ===");
//        cars.stream()
//                .min(Comparator.comparingInt(Auto::getYear))
//                .ifPresent(System.out::println);
//
//        System.out.println("\n=== 1.5 Самая новая ===");
//        cars.stream()
//                .max(Comparator.comparingInt(Auto::getYear))
//                .ifPresent(System.out::println);
//
//        System.out.println("\n=== 1.6 Пробег от 50000 до 100000 ===");
//        cars.stream()
//                .filter(c -> c.getMileage() >= 50000 && c.getMileage() <= 100000)
//                .forEach(System.out::println);
//
//        System.out.println("\n=== 1.7 Самая дорогая машина ===");
//        cars.stream()
//                .max(Comparator.comparingDouble(Auto::getPrice))
//                .ifPresent(System.out::println);
//
//        System.out.println("\n=== 1.8 Самая дешёвая машина ===");
//        cars.stream()
//                .min(Comparator.comparingDouble(Auto::getPrice))
//                .ifPresent(System.out::println);
//
//        System.out.println("\n=== 1.9 Пробег: по возрастанию ===");
//        cars.stream()
//                .sorted(Comparator.comparingLong(Auto::getMileage))
//                .forEach(System.out::println);
//
//        System.out.println("\n=== 1.9 Пробег: по убыванию ===");
//        cars.stream()
//                .sorted(Comparator.comparingLong(Auto::getMileage).reversed())
//                .forEach(System.out::println);
//
//        System.out.println("\n=== 1.10 Стоимость: по возрастанию ===");
//        cars.stream()
//                .sorted(Comparator.comparingDouble(Auto::getPrice))
//                .forEach(System.out::println);
//
//        System.out.println("\n=== 1.10 Стоимость: по убыванию ===");
//        cars.stream()
//                .sorted(Comparator.comparingDouble(Auto::getPrice).reversed())
//                .forEach(System.out::println);
//
//        System.out.println("\n=== 1.11 Пробег 20000–100000 и цена 10000–20000 ===");
//        cars.stream()
//                .filter(c -> c.getMileage() >= 20000 && c.getMileage() <= 100000
//                        && c.getPrice() >= 10000 && c.getPrice() <= 20000)
//                .forEach(System.out::println);
//
//        System.out.println("\n=== 1.12 Уникальные марки (distinct) ===");
//        cars.stream()
//                .map(Auto::getBrand)
//                .distinct()
//                .forEach(System.out::println);
//
//        // 1.13 Поиск по сложным критериям + исключение
//        String targetBrand = "BMW";
//        int minYear = 2016, maxYear = 2019;
//        long minMileage = 50000, maxMileage = 90000;
//        double minPrice = 18000, maxPrice = 23000;
//
//        Optional<Auto> found = cars.stream()
//                .filter(c -> c.getBrand().equals(targetBrand))
//                .filter(c -> c.getYear() >= minYear && c.getYear() <= maxYear)
//                .filter(c -> c.getMileage() >= minMileage && c.getMileage() <= maxMileage)
//                .filter(c -> c.getPrice() >= minPrice && c.getPrice() <= maxPrice)
//                .findFirst();
//
//        if (found.isPresent()) {
//            System.out.println("\n=== 1.13 Найдена машина по критериям ===");
//            System.out.println(found.get());
//        } else {
//            throw new NoMatchingCarException("Машина по заданным критериям не найдена");
//        }
//    }
//}
