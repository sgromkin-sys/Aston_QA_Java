package lesson2;

public class Lesson2 {

    // 1. Печатает три слова в столбец
    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }

    // 2. Проверяет знак суммы двух чисел
    public static void checkSumSign() {
        int a = 5;
        int b = -8;
        int sum = a + b;
        if (sum >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }

    // 3. Определяет цвет по значению value
    public static void printColor() {
        int value = 55;
        if (value <= 0) {
            System.out.println("Красный");
        } else if (value <= 100) {
            System.out.println("Желтый");
        } else {
            System.out.println("Зеленый");
        }
    }

    // 4. Сравнивает два числа
    public static void compareNumbers() {
        int a = 12;
        int b = 7;
        if (a >= b) {
            System.out.println("a >= b");
        } else {
            System.out.println("a < b");
        }
    }

    // 5. Проверяет, что сумма лежит в пределах от 10 до 20 включительно
    public static boolean isSumInRange(int a, int b) {
        int sum = a + b;
        return sum >= 10 && sum <= 20;
    }

    // 6. Печатает, положительное число или отрицательное (ноль — положительное)
    public static void printNumberSign(int number) {
        if (number >= 0) {
            System.out.println("Положительное");
        } else {
            System.out.println("Отрицательное");
        }
    }

    // 7. Возвращает true, если число отрицательное (ноль — положительное)
    public static boolean isNegative(int number) {
        return number < 0;
    }

    // 8. Печатает строку указанное количество раз
    public static void printStringMultipleTimes(String text, int count) {
        for (int i = 0; i < count; i++) {
            System.out.println(text);
        }
    }

    // 9. Определяет, является ли год високосным
    public static boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;
        } else if (year % 100 == 0) {
            return false;
        } else {
            return year % 4 == 0;
        }
    }

    // 10. Заменяет 0 на 1 и 1 на 0 в массиве
    public static void flipArray() {
        int[] array = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};
        for (int i = 0; i < array.length; i++) {
            array[i] = (array[i] == 0) ? 1 : 0;
        }
        // Выводим результат, чтобы убедиться, что замена сработала
        for (int value : array) {
            System.out.print(value + " ");
        }
        System.out.println();
    }

    // 11. Заполняет массив значениями 1..100
    public static void fillArray() {
        int[] array = new int[100];
        for (int i = 0; i < array.length; i++) {
            array[i] = i + 1;
        }
        // Печатаем первые и последние элементы для проверки
        System.out.println("Первый элемент: " + array[0] + ", последний: " + array[99]);
    }

    // 12. Умножает числа меньше 6 на 2
    public static void multiplySmallNumbers() {
        int[] array = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        for (int i = 0; i < array.length; i++) {
            if (array[i] < 6) {
                array[i] = array[i] * 2;
            }
        }
        for (int value : array) {
            System.out.print(value + " ");
        }
        System.out.println();
    }

    // 13. Заполняет диагональ квадратной матрицы единицами
    public static void fillDiagonal() {
        int n = 5;
        int[][] matrix = new int[n][n];
        for (int i = 0; i < n; i++) {
            matrix[i][i] = 1; // главная диагональ: индексы строк и столбцов совпадают
        }
        // Печатаем матрицу для наглядности
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    // 14. Возвращает массив длиной len, заполненный значением initialValue
    public static int[] createArray(int len, int initialValue) {
        int[] array = new int[len];
        for (int i = 0; i < len; i++) {
            array[i] = initialValue;
        }
        return array;
    }

    // Точка входа: вызываем все методы, чтобы проверить их работу
    public static void main(String[] args) {
        printThreeWords();
        System.out.println("---");

        checkSumSign();
        System.out.println("---");

        printColor();
        System.out.println("---");

        compareNumbers();
        System.out.println("---");

        System.out.println("Сумма 5 + 9 в пределах 10..20? " + isSumInRange(5, 9));    // true
        System.out.println("Сумма 5 + 4 в пределах 10..20? " + isSumInRange(5, 4));    // false
        System.out.println("---");

        printNumberSign(7);
        printNumberSign(-3);
        printNumberSign(0);
        System.out.println("---");

        System.out.println("Число -5 отрицательное? " + isNegative(-5)); // true
        System.out.println("Число 10 отрицательное? " + isNegative(10)); // false
        System.out.println("---");

        printStringMultipleTimes("Hello, Java!", 3);
        System.out.println("---");

        System.out.println("2024 високосный? " + isLeapYear(2024)); // true
        System.out.println("1900 високосный? " + isLeapYear(1900)); // false
        System.out.println("2000 високосный? " + isLeapYear(2000)); // true
        System.out.println("---");

        flipArray();
        System.out.println("---");

        fillArray();
        System.out.println("---");

        multiplySmallNumbers();
        System.out.println("---");

        fillDiagonal();
        System.out.println("---");

        int[] resultArray = createArray(7, 42);
        for (int value : resultArray) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}
