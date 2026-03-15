import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamApiExercises {

    static class Car {
        private String brand;
        private int year;
        private int price;

        public Car(String brand, int year, int price) {
            this.brand = brand;
            this.year = year;
            this.price = price;
        }

        public String getBrand() { return brand; }
        public int getYear() { return year; }
        public int getPrice() { return price; }

        @Override
        public String toString() {
            return "Car{brand='" + brand + "', year=" + year + ", price=" + price + '}';
        }
    }

    public static void main(String[] args) {
        List<Car> cars = List.of(
                new Car("BMW", 2022, 170000),        new Car("Toyota", 2018, 52000),    new Car("Audi", 2020, 110000),
                new Car("Tesla", 2023, 250000),      new Car("Renault", 2016, 40000),   new Car("Renault", 2021, 180000),
                new Car("Skoda", 2014, 45000),       new Car("BMW", 2019, 90000),       new Car("Toyota", 2019, 65000),
                new Car("Audi", 2017, 80000),        new Car("Tesla", 2022, 230000),    new Car("Ford", 2018, 70000),
                new Car("Mercedes", 2019, 140000),   new Car("Skoda", 2018, 47000),     new Car("BMW", 2022, 150000),
                new Car("Renault", 2018, 50000),     new Car("Audi", 2020, 120000),     new Car("Tesla", 2021, 210000),
                new Car("Ford", 2020, 75000),        new Car("Mercedes", 2022, 200000), new Car("Skoda", 2019, 50000),
                new Car("BMW", 2016, 85000),         new Car("Toyota", 2021, 72000),    new Car("Audi", 2019, 95000),
                new Car("Tesla", 2020, 190000),      new Car("Ford", 2017, 55000),      new Car("Mercedes", 2020, 160000),
                new Car("Skoda", 2021, 60000),       new Car("Renault", 2020, 130000),  new Car("Toyota", 2019, 60000),
                new Car("Audi", 2022, 140000),       new Car("Tesla", 2022, 240000),    new Car("Ford", 2021, 80000),
                new Car("Mercedes", 2018, 150000),   new Car("Skoda", 2020, 55000),     new Car("BMW", 2021, 145000),
                new Car("Toyota", 2022, 78000),      new Car("Audi", 2018, 88000),      new Car("Tesla", 2019, 180000),
                new Car("Ford", 2019, 72000)
        );

        // ══════════════════════════════════════════════════════════════════════
        // ZADANIE 1 – Sortowanie i filtrowanie
        // ══════════════════════════════════════════════════════════════════════
        System.out.println("=== Zadanie 1 – Sortowanie i filtrowanie ===");

        // Wszystkie samochody posortowane po roku (rosnąco), potem po marce (alfabetycznie)
        List<Car> sortedCars = cars.stream()
                .sorted(Comparator.comparingInt(Car::getYear)   // sortuj po roku rosnąco
                        .thenComparing(Car::getBrand))           // przy równym roku – alfabetycznie
                .collect(Collectors.toList());
        System.out.println("\n--- Posortowane po roku i marce ---");
        sortedCars.forEach(System.out::println);

        // Filtr 1: samochody wyprodukowane po 2020 roku
        List<Car> afterY2020 = cars.stream()
                .filter(car -> car.getYear() > 2020)            // Predicate – warunek na rok
                .sorted(Comparator.comparingInt(Car::getYear)
                        .thenComparing(Car::getBrand))
                .collect(Collectors.toList());
        System.out.println("\n--- Po 2020 roku ---");
        afterY2020.forEach(System.out::println);

        // Filtr 2: samochody droższe niż 100 000
        List<Car> over100k = cars.stream()
                .filter(car -> car.getPrice() > 100000)         // Predicate – warunek na cenę
                .sorted(Comparator.comparingInt(Car::getYear)
                        .thenComparing(Car::getBrand))
                .collect(Collectors.toList());
        System.out.println("\n--- Cena powyżej 100 000 ---");
        over100k.forEach(System.out::println);

        // Filtr 3: samochody z roku 2019, cena maksymalnie 120 000
        // Predicate łączy dwa warunki operatorem &&
        List<Car> y2019under120k = cars.stream()
                .filter(car -> car.getYear() == 2019 && car.getPrice() <= 120000)
                .sorted(Comparator.comparingInt(Car::getYear)
                        .thenComparing(Car::getBrand))
                .collect(Collectors.toList());
        System.out.println("\n--- Rok 2019, cena <= 120 000 ---");
        y2019under120k.forEach(System.out::println);

        System.out.println("\n-----------------------------------\n");

        // ══════════════════════════════════════════════════════════════════════
        // ZADANIE 2 – Transformacje
        // ══════════════════════════════════════════════════════════════════════
        System.out.println("=== Zadanie 2 – Transformacje ===");

        // Lista unikalnych marek posortowanych alfabetycznie
        // map() – wyciąga markę z każdego samochodu (Function: Car -> String)
        // distinct() – usuwa duplikaty
        // sorted() – sortuje alfabetycznie (naturalny porządek Stringa)
        List<String> uniqueBrands = cars.stream()
                .map(Car::getBrand)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("\n--- Unikalne marki ---");
        System.out.println(uniqueBrands);

        // Lista cen podniesionych o 10%
        // map() przekształca Car -> Double (cena * 1.10)
        List<Double> pricesPlus10 = cars.stream()
                .map(car -> car.getPrice() * 1.10)
                .collect(Collectors.toList());
        System.out.println("\n--- Ceny +10% ---");
        System.out.println(pricesPlus10);

        // Lista trzech najnowszych i jednocześnie najtańszych samochodów
        // Przyjęta interpretacja: priorytet to rok produkcji malejąco,
        // przy równym roku niższa cena.
        // reversed() – odwraca sortowanie po roku (malejąco)
        // thenComparingInt – przy równym roku sortuje po cenie rosnąco
        // limit(3) – bierze tylko pierwsze 3 elementy
        List<Car> top3NewestCheapest = cars.stream()
                .sorted(Comparator.comparingInt(Car::getYear).reversed()
                        .thenComparingInt(Car::getPrice))
                .limit(3)
                .collect(Collectors.toList());
        System.out.println("\n--- 3 najnowsze i najtańsze ---");
        top3NewestCheapest.forEach(System.out::println);

        System.out.println("\n-----------------------------------\n");

        // ══════════════════════════════════════════════════════════════════════
        // ZADANIE 3 – Zliczanie
        // ══════════════════════════════════════════════════════════════════════
        System.out.println("=== Zadanie 3 – Zliczanie ===");

        // count() – operacja terminalna zwracająca liczbę elementów typu long
        // filter() z podwójnym warunkiem: cena < 80 000 AND rok > 2021
        // obliczenie: 2026 - year < 5  =>  year > 2021  =>  roczniki 2022 i 2023
        long countCheapAndNew = cars.stream()
                .filter(car -> car.getPrice() < 80000 && car.getYear() > 2021)
                .count();
        System.out.println("\n--- Tańsze niż 80 000 i młodsze niż 5 lat ---");
        System.out.println("Liczba: " + countCheapAndNew);

        System.out.println("\n-----------------------------------\n");

        // ══════════════════════════════════════════════════════════════════════
        // ZADANIE 4 – Sprawdzanie warunków
        // ══════════════════════════════════════════════════════════════════════
        System.out.println("=== Zadanie 4 – Sprawdzanie warunków ===");

        // anyMatch() – zwraca true jeśli CHOĆ JEDEN element spełnia warunek
        // operacja short-circuit – kończy się przy pierwszym dopasowaniu
        // Predicate sprawdza dwa warunki: cena > 200 000 AND rok > 2020
        boolean exists = cars.stream()
                .anyMatch(car -> car.getPrice() > 200000 && car.getYear() > 2020);
        System.out.println("\n--- Droższy niż 200 000 i po 2020 roku ---");
        System.out.println("Istnieje: " + exists);

        System.out.println("\n-----------------------------------\n");

        // ══════════════════════════════════════════════════════════════════════
        // ZADANIE 5 – Mapy
        // ══════════════════════════════════════════════════════════════════════
        System.out.println("=== Zadanie 5 – Mapy ===");

        // Mapa: marka -> najniższa cena
        // toMap(keyMapper, valueMapper, mergeFunction)
        // mergeFunction Integer::min – przy konflikcie wybierz mniejszą cenę
        Map<String, Integer> minPriceByBrand = cars.stream()
                .collect(Collectors.toMap(
                        Car::getBrand,      // klucz: marka
                        Car::getPrice,      // wartość: cena
                        Integer::min        // konflikt: wybierz mniejszą cenę
                ));
        System.out.println("\n--- Najniższa cena per marka ---");
        minPriceByBrand.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(e -> System.out.println(e.getKey() + " -> " + e.getValue()));

        // Mapa: marka -> najwyższa cena
        // mergeFunction Integer::max – przy konflikcie wybierz większą cenę
        Map<String, Integer> maxPriceByBrand = cars.stream()
                .collect(Collectors.toMap(
                        Car::getBrand,      // klucz: marka
                        Car::getPrice,      // wartość: cena
                        Integer::max        // konflikt: wybierz większą cenę
                ));
        System.out.println("\n--- Najwyższa cena per marka ---");
        maxPriceByBrand.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(e -> System.out.println(e.getKey() + " -> " + e.getValue()));

        // Mapa: marka -> najwyższa cena
        // tylko samochody młodsze niż 5 lat (year > 2021) i droższe niż 70 000
        // obliczenie: 2026 - year < 5  =>  year > 2021  =>  roczniki 2022 i 2023
        // konflikt: Integer::max – przy tej samej marce wybierz wyższą cenę
        Map<String, Integer> filteredMap = cars.stream()
                .filter(car -> car.getYear() > 2021 && car.getPrice() > 70000)
                .collect(Collectors.toMap(
                        Car::getBrand,      // klucz: marka
                        Car::getPrice,      // wartość: cena
                        Integer::max        // konflikt: wybierz wyższą cenę
                ));
        System.out.println("\n--- Młodsze niż 5 lat i droższe niż 70 000 (marka -> max cena) ---");
        filteredMap.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(e -> System.out.println(e.getKey() + " -> " + e.getValue()));

        System.out.println("\n-----------------------------------\n");

        // ══════════════════════════════════════════════════════════════════════
        // ZADANIE 6 – Najczęściej występująca marka
        // ══════════════════════════════════════════════════════════════════════
        System.out.println("=== Zadanie 6 – Najczęściej występująca marka ===");

        // groupingBy(Car::getBrand) – grupuje samochody po marce
        // counting() – liczy wystąpienia w każdej grupie -> Map<String, Long>
        // max(comparingByValue()) – szuka wpisu z najwyższą liczbą wystąpień
        // map(Map.Entry::getKey) – wyciąga samą markę z Optional<Map.Entry>
        // orElse("brak") – wartość domyślna gdy strumień jest pusty
        String mostFrequentBrand = cars.stream()
                .collect(Collectors.groupingBy(Car::getBrand, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("brak");
        System.out.println("\n--- Najczęściej występująca marka ---");
        System.out.println(mostFrequentBrand);

        System.out.println("\n-----------------------------------\n");

        // ══════════════════════════════════════════════════════════════════════
        // ZADANIE 7 – Średnia cena per marka
        // ══════════════════════════════════════════════════════════════════════
        System.out.println("=== Zadanie 7 – Średnia cena per marka ===");

        // groupingBy(Car::getBrand) – grupuje po marce
        // averagingInt(Car::getPrice) – kolektor downstream obliczający średnią cen w grupie
        // wynik: Map<String, Double> – marka -> średnia cena
        Map<String, Double> avgPriceByBrand = cars.stream()
                .collect(Collectors.groupingBy(
                        Car::getBrand,
                        Collectors.averagingInt(Car::getPrice)  // średnia cen w grupie
                ));
        System.out.println("\n--- Średnia cena per marka ---");
        avgPriceByBrand.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(e -> System.out.printf("%s -> %.2f%n", e.getKey(), e.getValue()));
    }
}