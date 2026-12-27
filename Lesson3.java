package Lesson3;

import java.util.ArrayList;
import java.util.List;

// Класс Product (Товар)
class Product {
    private String name;
    private String productionDate;
    private String manufacturer;
    private String countryOfOrigin;
    private double price;
    private boolean isReserved;

    // Конструктор для заполнения полей при создании объекта
    public Product(String name, String productionDate, String manufacturer,
                   String countryOfOrigin, double price, boolean isReserved) {
        this.name = name;
        this.productionDate = productionDate;
        this.manufacturer = manufacturer;
        this.countryOfOrigin = countryOfOrigin;
        this.price = price;
        this.isReserved = isReserved;
    }

    // Метод для вывода информации об объекте в консоль
    public void printInfo() {
        System.out.println("Товар: " + name);
        System.out.println("Дата производства: " + productionDate);
        System.out.println("Производитель: " + manufacturer);
        System.out.println("Страна происхождения: " + countryOfOrigin);
        System.out.println("Цена: " + price + " руб.");
        System.out.println("Состояние бронирования: " + (isReserved ? "Забронирован" : "Свободен"));
        System.out.println("--------------------------");
    }
}

// Класс Park с внутренним классом Attraction
class Park {
    private String parkName;
    private List<Attraction> attractions;

    public Park(String parkName) {
        this.parkName = parkName;
        this.attractions = new ArrayList<>();
    }

    public void addAttraction(String name, String workingHours, double cost) {
        attractions.add(new Attraction(name, workingHours, cost));
    }

    public void printAttractions() {
        System.out.println("Парк: " + parkName);
        System.out.println("Список аттракционов:");
        for (Attraction attraction : attractions) {
            attraction.printInfo();
        }
        System.out.println("==========================");
    }

    // Внутренний класс Attraction
    public class Attraction {
        private String name;
        private String workingHours;
        private double cost;

        public Attraction(String name, String workingHours, double cost) {
            this.name = name;
            this.workingHours = workingHours;
            this.cost = cost;
        }

        public void printInfo() {
            System.out.println("- " + name + " | Время работы: " + workingHours + " | Стоимость: " + cost + " руб.");
        }
    }
}

// Публичный класс Lesson3 — точка входа
public class Lesson3 {
    public static void main(String[] args) {
        // Объявляем массив из 5 товаров
        Product[] productsArray = new Product[5];

        // Заполняем массив объектами
        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025",
                "Samsung Corp.", "Korea", 5599.0, true);
        productsArray[1] = new Product("Apple MacBook Air", "15.01.2025",
                "Apple Inc.", "USA", 120000.0, false);
        productsArray[2] = new Product("Sony WH-1000XM5", "10.11.2024",
                "Sony Corporation", "Japan", 35000.0, true);
        productsArray[3] = new Product("Xiaomi Mi Band 8", "05.12.2024",
                "Xiaomi Inc.", "China", 4500.0, false);
        productsArray[4] = new Product("Canon EOS R6", "20.01.2025",
                "Canon Inc.", "Japan", 180000.0, true);

        // Выводим информацию о каждом товаре
        System.out.println("=== Список товаров ===");
        for (Product product : productsArray) {
            product.printInfo();
        }

        // Создаём объект Park и добавляем аттракционы
        Park centralPark = new Park("Центральный парк аттракционов");
        centralPark.addAttraction("Колесо обозрения", "10:00 - 22:00", 500.0);
        centralPark.addAttraction("Американские горки", "11:00 - 23:00", 700.0);
        centralPark.addAttraction("Комната смеха", "10:00 - 21:00", 300.0);

        centralPark.printAttractions();
    }
}
