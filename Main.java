import UnitOne.Fraction;
import UnitTwo.Cat;
import UnitTwo.Meowable;
import UnitTwo.MeowUtils;
import UnitThree.ListProcessor;
import UnitFour.OlympiadResults;
import UnitFive.ConsonantAnalyzer;
import UnitSix.QueueChecker;
import UnitSeven.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("ЛАБОРАТОРНАЯ РАБОТА №5 — Вариант 2");
        while (true) {
            System.out.println("\nМЕНЮ");
            System.out.println("1 — Задание 1: Дробь");
            System.out.println("2 — Задание 2: Кот");
            System.out.println("3 — Задание 3: Удаление из списка");
            System.out.println("4 — Задание 4: Олимпиада ");
            System.out.println("5 — Задание 5: Анализ текста");
            System.out.println("6 — Задание 6: Очередь");
            System.out.println("7 — Задание 7: Stream");
            System.out.println("0 — Выход");
            System.out.print("Выберите номер задания: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(" Неверный ввод. Введите число от 0 до 7.");
                continue;
            }

            switch (choice) {
                case 1 -> runTask1();
                case 2 -> runTask2();
                case 3 -> runTask3();
                case 4 -> runTask4();
                case 5 -> runTask5();
                case 6 -> runTask6();
                case 7 -> runTask7();
                case 0 -> {
                    System.out.println("Выход.");
                    scanner.close();
                    return;
                }
                default -> System.out.println(" Неверный номер. Попробуйте снова.");
            }
        }
    }

    private static void runTask1() {
        System.out.println("\n Задание 1: Дробь ");
        System.out.print("Введите числитель: ");
        int numerator = scanner.nextInt();
        System.out.print("Введите знаменатель: ");
        int denominator = scanner.nextInt();
        Fraction fraction = new Fraction(numerator, denominator);
        System.out.println("Ваша дробь: " + fraction);
        System.out.println("Вещественное значение: " + fraction.getValue());

        System.out.print("Введите новые числитель и знаменатель (через пробел): ");
        int newNumerator = scanner.nextInt();
        int newDenominator = scanner.nextInt();
        fraction.set(newNumerator, newDenominator);
        System.out.println("После изменения: " + fraction + " → " + fraction.getValue());
        scanner.nextLine(); // очистка
    }

    private static void runTask2() {
        System.out.println("\n Задание 2: Кот ");
        System.out.print("Введите имя кота: ");
        String catName = scanner.nextLine();
        Cat myCat = new Cat(catName);
        System.out.print("Сколько раз кот должен мяукнуть? ");
        int meowCount = scanner.nextInt();

        Meowable[] catArray = new Meowable[meowCount];
        Arrays.fill(catArray, myCat);
        MeowUtils.makeAllMeow(catArray);

        System.out.println("Кот \"" + catName + "\" мяукнул " + myCat.getMeowCount() + " раз(а).");
        scanner.nextLine();
    }

    private static void runTask3() {
        System.out.println("\n Задание 3: Удаление всех вхождений значения из списка");
        System.out.print("Введите размер списка: ");
        int listSize = scanner.nextInt();
        List<String> stringList = new ArrayList<>();
        for (int idx = 0; idx < listSize; idx++) {
            System.out.print("Элемент " + (idx + 1) + ": ");
            stringList.add(scanner.next());
        }
        System.out.print("Введите значение для удаления: ");
        String valueToRemove = scanner.next();
        System.out.println("Было: " + stringList);
        ListProcessor.removeElementsByValue(stringList, valueToRemove);
        System.out.println("Стало: " + stringList);
        scanner.nextLine(); // очистка
    }

    private static void runTask4() {
        System.out.println("\n Задание 4: Олимпиада ");
        if (!Files.exists(Paths.get("olympiad.txt"))) {
            System.out.println(" Файл 'olympiad.txt' не найден!");
            System.out.println("Поместите файл в корневую папку проекта.");
            return;
        }
        try {
            OlympiadResults.findWinners("olympiad.txt");
        } catch (IOException e) {
            System.out.println(" Ошибка: " + e.getMessage());
        }
    }

    private static void runTask5() {
        System.out.println("\n Задание 5: Анализ текста (введите текст на русском) ");
        System.out.println("Введите текст (одну строку):");
        String text = scanner.nextLine();
        String tempFile = "temp_task5.txt";
        try {
            Files.write(Paths.get(tempFile), Collections.singletonList(text));
            ConsonantAnalyzer.analyze(tempFile);
        } catch (IOException e) {
            System.out.println(" Ошибка при анализе текста.");
        } finally {
            try {
                Files.deleteIfExists(Paths.get(tempFile));
            } catch (IOException ignored) {}
        }
    }

    private static void runTask6() {
        System.out.println("\n Задание 6: Очередь и проверка участка ");
        System.out.print("Введите размер очереди: ");
        int size = scanner.nextInt();
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < size; i++) {
            System.out.print("Элемент " + (i + 1) + ": ");
            queue.add(scanner.nextInt());
        }
        System.out.print("Введите i и j (i <= j, отсчёт с 0): ");
        int i = scanner.nextInt();
        int j = scanner.nextInt();
        boolean equal = QueueChecker.isSegmentEqual(queue, i, j);
        System.out.println("Очередь: " + queue);
        System.out.println("Все элементы с " + i + " по " + j + " равны? " + (equal ? "Да" : "Нет"));
        scanner.nextLine(); // очистка
    }

    private static void runTask7() {
        System.out.println("\n Задание 7.1: Обработка точек ");
        System.out.print("Сколько точек ввести? ");
        int n = scanner.nextInt();
        List<Point> points = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Точка " + (i + 1) + " — x y: ");
            int x = scanner.nextInt();
            int y = scanner.nextInt();
            points.add(new Point(x, y));
        }
        Polyline pl = StreamProcessor.processPoints(points);
        System.out.println("Результат: " + pl);

        System.out.println("\n= Задание 7.2: Группировка из файла people.txt ");
        if (!Files.exists(Paths.get("people.txt"))) {
            System.out.println(" Файл 'people.txt' не найден!");
            System.out.println("Поместите файл в корневую папку проекта.");
        } else {
            try {
                Map<Integer, List<String>> groups = StreamProcessor.groupPeopleByNumber("people.txt");
                if (groups.isEmpty()) {
                    System.out.println("(нет записей с номерами)");
                } else {
                    groups.entrySet().stream()
                            .sorted(Map.Entry.comparingByKey())
                            .forEach(e -> System.out.println(e.getKey() + " → " + e.getValue()));
                }
            } catch (IOException e) {
                System.out.println(" Ошибка: " + e.getMessage());
            }
        }
        scanner.nextLine();
    }
}