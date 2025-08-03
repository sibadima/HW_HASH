import java.util.*;

public class Main {

    public static void main(String[] args) {

        Map<Address, Integer> costPerAddress = new HashMap<>();

        costPerAddress.put(new Address("Россия", "Калининград"), 30);
        costPerAddress.put(new Address("Россия", "Москва"), 20);
        costPerAddress.put(new Address("Польша", "Гданьск"), 15);

        Scanner scanner = new Scanner(System.in);
        int total = 0;
        Set<String> uniqueCountries = new HashSet<>();


        while (true) {
            System.out.println("Введите страну или 'end'");
            String country = scanner.nextLine();
            if (country.equals("end")) {
                break;
            }

            System.out.println("Введите город:");
            String city = scanner.nextLine();

            System.out.println("Введите вес (кг):");
            int weight = Integer.parseInt(scanner.nextLine());

            Address inputAddress = new Address(country, city);

            if (costPerAddress.containsKey(inputAddress)) {
                int cost = costPerAddress.get(inputAddress) * weight;
                total += cost;
                uniqueCountries.add(country);
                System.out.println("Стоимость доставки составит: " + cost + " руб.");
                System.out.println("Общая стоимость всех доставок: " + total + " руб.");
            } else {
                System.out.println("Доставки по этому адресу нет");
            }

        }
        System.out.println("Уникальных стран с доставкой: " + uniqueCountries.size());


    }
}