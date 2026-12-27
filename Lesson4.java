package Lesson4;

import java.util.Arrays;

// ==================== ЗАДАНИЕ 1 ====================

// Класс Животное — родитель для Собаки и Кота
class Animal {
    private static int animalCount = 0;   // счётчик всех созданных животных
    protected String name;                // имя животного

    public Animal(String name) {
        this.name = name;
        animalCount++;
    }

    public static int getAnimalCount() {
        return animalCount;
    }

    public String getName() {
        return name;
    }
}

// Класс Собака
class Dog extends Animal {
    private static int dogCount = 0;          // счётчик созданных собак
    private static final int MAX_RUN = 500;   // ограничение бега, м
    private static final int MAX_SWIM = 10;   // ограничение плавания, м

    public Dog(String name) {
        super(name);
        dogCount++;
    }

    public static int getDogCount() {
        return dogCount;
    }

    public void run(int distance) {
        if (distance >= 0 && distance <= MAX_RUN) {
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не может пробежать " + distance
                    + " м. (максимум " + MAX_RUN + " м.)");
        }
    }

    public void swim(int distance) {
        if (distance >= 0 && distance <= MAX_SWIM) {
            System.out.println(name + " проплыл " + distance + " м.");
        } else {
            System.out.println(name + " не может проплыть " + distance
                    + " м. (максимум " + MAX_SWIM + " м.)");
        }
    }
}

// Класс Кот
class Cat extends Animal {
    private static int catCount = 0;          // счётчик созданных котов
    private static final int MAX_RUN = 200;   // ограничение бега, м
    private boolean isSatiated = false;       // сытость: по умолчанию кот голоден
    private final int appetite;               // сколько еды коту нужно для сытости

    public Cat(String name, int appetite) {
        super(name);
        this.appetite = appetite;
        catCount++;
    }

    public static int getCatCount() {
        return catCount;
    }

    public boolean isSatiated() {
        return isSatiated;
    }

    public void run(int distance) {
        if (distance >= 0 && distance <= MAX_RUN) {
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не может пробежать " + distance
                    + " м. (максимум " + MAX_RUN + " м.)");
        }
    }

    // Кот не умеет плавать
    public void swim(int distance) {
        System.out.println(name + " не умеет плавать.");
    }

    // Кот кушает из миски
    public void eat(Bowl bowl) {
        if (isSatiated) {
            System.out.println(name + " уже сыт и не притронется к еде.");
        } else if (bowl.takeFood(appetite)) {
            // Еды хватило — кот поел всё за один раз и наелся
            isSatiated = true;
            System.out.println(name + " покушал " + appetite
                    + " ед. и наелся. В миске осталось: " + bowl.getFood());
        } else {
            // Еды мало — кот её вообще не трогает, полусытых котов не бывает
            System.out.println(name + " не стал кушать: еды мало (нужно " + appetite
                    + ", а в миске " + bowl.getFood() + "). Кот остался голодным.");
        }
    }
}

// Класс Миска с едой
class Bowl {
    private int food;   // текущее количество еды в миске

    public Bowl(int food) {
        // Еда в миске не может быть отрицательной и при создании
        this.food = Math.max(food, 0);
    }

    public int getFood() {
        return food;
    }

    // Метод добавления еды в миску
    public void addFood(int amount) {
        if (amount > 0) {
            food += amount;
            System.out.println("В миску добавили " + amount + " ед. еды. Теперь еды: " + food);
        } else {
            System.out.println("Добавить можно только положительное количество еды.");
        }
    }

    // Забирает еду из миски. Возвращает true, если еды хватило.
    // Если еды меньше, чем просит кот, ничего не забирает (кот её не трогает),
    // поэтому отрицательное количество появиться не может.
    public boolean takeFood(int amount) {
        if (amount <= food) {
            food -= amount;
            return true;
        }
        return false;
    }
}

// ==================== ЗАДАНИЕ 2 ====================

// Интерфейс геометрической фигуры
interface GeometricShape {
    // Абстрактные методы, которые обязана реализовать каждая фигура
    String getFillColor();      // цвет заливки
    String getBorderColor();    // цвет границы
    double area();              // площадь
    double[] sides();           // стороны фигуры (для круга — одна «сторона»: длина окружности)

    // Дефолтный метод расчёта периметра: сумма всех сторон фигуры.
    // Работает сразу для круга, прямоугольника и треугольника.
    default double perimeter() {
        double p = 0;
        for (double side : sides()) {
            p += side;
        }
        return p;
    }

    // Дефолтный метод вывода характеристик фигуры в консоль
    default void printInfo() {
        System.out.println("Периметр: " + String.format("%.2f", perimeter()));
        System.out.println("Площадь: " + String.format("%.2f", area()));
        System.out.println("Цвет фона: " + getFillColor());
        System.out.println("Цвет границ: " + getBorderColor());
        System.out.println("--------------------------");
    }
}

// Круг
class Circle implements GeometricShape {
    private final double radius;
    private final String fillColor;
    private final String borderColor;

    public Circle(double radius, String fillColor, String borderColor) {
        this.radius = radius;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    // У круга одна «сторона» — длина окружности, поэтому дефолтный
    // метод perimeter() вернёт именно её
    @Override
    public double[] sides() {
        return new double[] { 2 * Math.PI * radius };
    }

    @Override
    public String getFillColor() {
        return fillColor;
    }

    @Override
    public String getBorderColor() {
        return borderColor;
    }
}

// Прямоугольник
class Rectangle implements GeometricShape {
    private final double width;
    private final double height;
    private final String fillColor;
    private final String borderColor;

    public Rectangle(double width, double height, String fillColor, String borderColor) {
        this.width = width;
        this.height = height;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    @Override
    public double area() {
        return width * height;
    }

    // Четыре стороны: две ширины и две высоты
    @Override
    public double[] sides() {
        return new double[] { width, height, width, height };
    }

    @Override
    public String getFillColor() {
        return fillColor;
    }

    @Override
    public String getBorderColor() {
        return borderColor;
    }
}

// Треугольник
class Triangle implements GeometricShape {
    private final double a;
    private final double b;
    private final double c;
    private final String fillColor;
    private final String borderColor;

    public Triangle(double a, double b, double c, String fillColor, String borderColor) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    // Площадь по формуле Герона
    @Override
    public double area() {
        double p = (a + b + c) / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    @Override
    public double[] sides() {
        return new double[] { a, b, c };
    }

    @Override
    public String getFillColor() {
        return fillColor;
    }

    @Override
    public String getBorderColor() {
        return borderColor;
    }
}

// ==================== ТОЧКА ВХОДА ====================

public class Lesson4 {
    public static void main(String[] args) {
        // ---------- Задание 1 ----------
        System.out.println("===== ЗАДАНИЕ 1: Животные =====");

        Dog dogBobik = new Dog("Бобик");
        Dog dogSharik = new Dog("Шарик");
        Cat catBarsik = new Cat("Барсик", 15);
        Cat catMurzik = new Cat("Мурзик", 10);
        Cat catRyzhik = new Cat("Рыжик", 20);

        dogBobik.run(150);      // Бобик пробежал 150 м.
        dogBobik.run(600);      // не может: больше 500
        dogBobik.swim(8);       // Бобик проплыл 8 м.
        dogBobik.swim(15);      // не может: больше 10

        catBarsik.run(120);     // Барсик пробежал 120 м.
        catBarsik.run(250);     // не может: больше 200
        catMurzik.swim(5);      // кот не умеет плавать

        System.out.println();
        System.out.println("--- Коты кушают из миски ---");

        Bowl bowl = new Bowl(30);   // миска с 30 ед. еды
        Cat[] cats = { catBarsik, catMurzik, catRyzhik };

        for (Cat cat : cats) {
            cat.eat(bowl);
        }

        // Попытка съесть больше, чем есть в миске (10 еды, просят 15-20)
        System.out.println("\n--- Проверка: в миске еды меньше, чем нужно ---");
        bowl.addFood(5);
        for (Cat cat : cats) {
            cat.eat(bowl);
        }

        System.out.println("\n--- Сытость котов ---");
        for (Cat cat : cats) {
            System.out.println(cat.getName() + ": "
                    + (cat.isSatiated() ? "сыт" : "голоден"));
        }

        System.out.println();
        System.out.println("--- Подсчёт животных ---");
        System.out.println("Создано котов: " + Cat.getCatCount());
        System.out.println("Создано собак: " + Dog.getDogCount());
        System.out.println("Создано животных всего: " + Animal.getAnimalCount());

        // ---------- Задание 2 ----------
        System.out.println("\n===== ЗАДАНИЕ 2: Геометрические фигуры =====");

        GeometricShape[] shapes = {
                new Circle(5, "жёлтый", "красный"),
                new Rectangle(4, 6, "зелёный", "синий"),
                new Triangle(3, 4, 5, "белый", "чёрный")
        };

        for (GeometricShape shape : shapes) {
            shape.printInfo();
        }
    }
}
