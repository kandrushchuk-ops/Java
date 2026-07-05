package task_19;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        //  города
        List<City> cities = List.of(
                new City(1, "Москва", 13000000, Continent.EUROPE),
                new City(2, "Токио", 14000000, Continent.ASIA),
                new City(3, "Каир", 10000000, Continent.AFRICA),
                new City(4, "Нью-Йорк", 8500000, Continent.NORTH_AMERICA),
                new City(5, "Сан-Паулу", 12000000, Continent.SOUTH_AMERICA),
                new City(6, "Дели", 32000000, Continent.ASIA),
                new City(7, "Лондон", 9000000, Continent.EUROPE),
                new City(8, "Сидней", 5000000, Continent.OCEANIA),
                new City(9, "Берлин", 3700000, Continent.EUROPE),
                new City(10, "Джакарта", 11000000, Continent.ASIA)
        );


        StringProcessor toUpperCase = s -> s.toUpperCase();
        System.out.println("Lambda uppercase: " + toUpperCase.process("hello world"));
        System.out.println();

        Continent targetContinent = Continent.ASIA;


        cities.stream()
                .filter(c -> c.getContinent() == targetContinent)
                .max(Comparator.comparingLong(City::getPopulation))
                .ifPresent(c -> System.out.println("2.2 Max population on " + targetContinent + ": " + c));

        //  (filter + min)
        cities.stream()
                .filter(c -> c.getContinent() == targetContinent)
                .min(Comparator.comparingLong(City::getPopulation))
                .ifPresent(c -> System.out.println("2.3 Min population on " + targetContinent + ": " + c));
        System.out.println();

        //  (max)
        cities.stream()
                .max(Comparator.comparingLong(City::getPopulation))
                .ifPresent(c -> System.out.println("2.4 Max population overall: " + c));

        //  (min)
        cities.stream()
                .min(Comparator.comparingLong(City::getPopulation))
                .ifPresent(c -> System.out.println("2.5 Min population overall: " + c));
        System.out.println();

        //  (filter + findFirst)
        cities.stream()
                .filter(c -> c.getPopulation() > 1_000_000)
                .findFirst()
                .ifPresent(c -> System.out.println("2.6 First city > 1M: " + c));

        //  (filter)
        List<City> bigCities = cities.stream()
                .filter(c -> c.getPopulation() > 1_000_000)
                .collect(Collectors.toList());
        System.out.println("2.7 Cities > 1M count: " + bigCities.size());
        bigCities.forEach(System.out::println);
        System.out.println();

        //  (map)
        List<String> cityNames = cities.stream()
                .map(City::getName)
                .collect(Collectors.toList());
        System.out.println("2.8 City names: " + cityNames);
    }
}
