import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class Tasks {
    private final Scanner scanner = new Scanner(System.in);
    private final Getter getter = new Getter(scanner);
    private final ArrayList<Box<?>> boxList = new ArrayList<>();
    private final ArrayList<Storage<?>> storageList = new ArrayList<>();

    public void start() {
        mainMenu();
    }

    private void mainMenu() {
        while (true) {
            System.out.println("Категории:");
            System.out.println("1) Коробки");
            System.out.println("2) Хранилища");
            System.out.println("3) Функции");
            System.out.println("Введите 0 для выхода\n");

            int category = getter.getInt(0, 3, "Введите номер категории: ");
            System.out.println();

            if (category == 0) {
                System.out.println("Работа завершена.");
                break;
            }

            switch (category) {
                case 1 -> boxMenu();
                case 2 -> storageMenu();
                case 3 -> demo_3();
            }
        }
    }

    private void boxMenu() {
        while (true) {
            System.out.println("""
                    
                    Выберите действие:
                    1) Добавить коробку
                    2) Положить объект в коробку
                    3) Извлечь объект из коробки
                    4) Осмотреть коробки
                    5) Удалить коробку
                    Введите 0 для возвращения в меню
                    """);

            int choice = getter.getInt(0, 5, "Введите номер действия: ");
            if (choice == 0) {
                break;
            }

            switch (choice) {
                case 1 -> addBox();
                case 2 -> putInBox();
                case 3 -> getFromBox();
                case 4 -> inspectBoxes();
                case 5 -> removeBox();
            }
        }
    }

    private void addBox() {
        System.out.println("""
                выберите тип содержимого:
                1) Целое число
                2) Нецелое число
                3) Строка
                4) Случайная точка
                """);

        int typeChoice = getter.getInt(1, 4, "");
        switch (typeChoice) {
            case 1 -> boxList.add(new Box<>(Integer.class));
            case 2 -> boxList.add(new Box<>(Float.class));
            case 3 -> boxList.add(new Box<>(String.class));
            case 4 -> boxList.add(new Box<>(Point3D.class));
        }
        System.out.println("Коробка успешно добавлена");
    }

    @SuppressWarnings("unchecked")
    private void putInBox() {
        if (boxList.isEmpty()) {
            System.out.println("Ошибка! Коробк нет");
            return;
        }

        int number = getter.getInt("Введите номер коробки: ");
        if (number < 1 || number > boxList.size()) {
            System.out.println("Ошибка! Такая коробка отсутствует");
            return;
        }

        Box<?> rawBox = boxList.get(number - 1);
        if (rawBox.isFull()) {
            System.out.println("Ошибка! В выбранной коробке уже есть данные");
            return;
        }

        Class<?> type = rawBox.getType();
        if (type == Integer.class) {
            int val = getter.getInt("Введите целое число: ");
            ((Box<Integer>) rawBox).put(val);
            System.out.println("Значение добавилось в коробку " + number);
        } else if (type == Float.class) {
            float val = getter.getFloat("Введите нецелое число: ");
            ((Box<Float>) rawBox).put(val);
            System.out.println("Значение добавилось в коробку " + number);
        } else if (type == String.class) {
            System.out.print("Введите строку: ");
            String val = scanner.nextLine();
            ((Box<String>) rawBox).put(val);
            System.out.println("Значение добавилось в коробку " + number);
        } else if (type == Point3D.class) {
            putRandomPoint3D((Box<Point3D>) rawBox);
            System.out.println("DEBUG: type=" + rawBox.getType() + ", isFull=" + rawBox.isFull());
            System.out.println("Случайная точка добавилась в коробку " + number);
        }
    }

    private void getFromBox() {
        if (boxList.isEmpty()) {
            System.out.println("Список коробок пуст");
            return;
        }

        int number = getter.getInt(1, boxList.size(),
                "Введите номер коробки от 1 до " + boxList.size() + ": ");

        Box<?> box = boxList.get(number - 1);
        Object content = box.get();

        String formattedContent;
        if (content == null) {
            formattedContent = "null";
        } else if (content instanceof String str) {
            formattedContent = "\"" + str + "\"";
        } else {
            formattedContent = content.toString();
        }

        System.out.println("Тип содержимого: " + getTypeName(box.getType()));
        System.out.println("Содержимое: " + formattedContent);
    }

    private void inspectBoxes() {
        if (boxList.isEmpty()) {
            System.out.println("Список коробок пуст");
            return;
        }

        for (int i = 0; i < boxList.size(); i++) {
            Box<?> box = boxList.get(i);
            System.out.println("Коробка " + (i + 1) + " (" + getTypeName(box.getType()) + ")");
        }
    }

    private void removeBox() {
        if (boxList.isEmpty()) {
            System.out.println("Список коробок пуст");
            return;
        }

        int number = getter.getInt(1, boxList.size(),
                "Введите номер коробки от 1 до " + boxList.size() + ": ");

        boxList.remove(number - 1);
        System.out.println("Коробка удалена");
    }

    private void storageMenu() {
        while (true) {
            System.out.println("""
                    Выберите действие:
                    1) Добавить хранилище
                    2) Осмотреть хранилище
                    Введите 0 для возвращения в меню
                    """);

            int choice = getter.getInt(0, 2, "");
            if (choice == 0) {
                break;
            }

            switch (choice) {
                case 1 -> addStorage();
                case 2 -> inspectStorage();
            }
        }
    }

    private void addStorage() {
        System.out.println("""
                Выберите тип:
                1) Целое число
                2) Нецелое число
                3) Строка
                """);
        int typeChoice = getter.getInt(1, 3, "");

        System.out.println("""
                Выберите, что положить:
                1) null
                2) Значение
                """);
        int valueChoice = getter.getInt(1, 2, "");

        switch (typeChoice) {
            case 1 -> {
                Integer val = (valueChoice == 2) ? getter.getInt("Введите целое число: ") : null;
                storageList.add(new Storage<>(Integer.class, val));
            }
            case 2 -> {
                Float val = (valueChoice == 2) ? getter.getFloat("Введите нецелое число: ") : null;
                storageList.add(new Storage<>(Float.class, val));
            }
            case 3 -> {
                String val = null;
                if (valueChoice == 2) {
                    System.out.print("Введите строку: ");
                    val = scanner.nextLine();
                }
                storageList.add(new Storage<>(String.class, val));
            }
        }
        System.out.println("Хранилище успешно добавлено");
    }

    @SuppressWarnings("unchecked")
    private void inspectStorage() {
        if (storageList.isEmpty()) {
            System.out.println("Список хранилищ пуст");
            return;
        }

        for (int i = 0; i < storageList.size(); i++) {
            Storage<?> storage = storageList.get(i);
            System.out.println("Хранилище " + (i + 1) + " (" + getTypeName(storage.getType()) + ")");
        }

        int number = getter.getInt(1, storageList.size(), "Введите номер хранилища: ");
        Storage<?> rawStorage = storageList.get(number - 1);
        Class<?> type = rawStorage.getType();

        Object result = null;
        if (type == Integer.class) {
            int alt = getter.getInt("Введите альтернативное целое число: ");
            result = ((Storage<Integer>) rawStorage).get(alt);
        } else if (type == Float.class) {
            float alt = getter.getFloat("Введите альтернативное нецелое число: ");
            result = ((Storage<Float>) rawStorage).get(alt);
        } else if (type == String.class) {
            System.out.print("Введите альтернативную строку: ");
            String alt = scanner.nextLine();
            result = ((Storage<String>) rawStorage).get(alt);
        }

        System.out.println("Полученное значение: " + result);
    }

    private String getTypeName(Class<?> type) {
        if (type == Integer.class) return "Целое число";
        if (type == Float.class) return "Нецелое число";
        if (type == String.class) return "Строка";
        if (type == Point3D.class) return "Случайная точка";
        return type.getSimpleName();
    }

    private static void putRandomPoint3D(Box<? super Point3D> box) {
        int x = ThreadLocalRandom.current().nextInt(-100, 101);
        int y = ThreadLocalRandom.current().nextInt(-100, 101);
        int z = ThreadLocalRandom.current().nextInt(-100, 101);
        box.put(new Point3D(x, y, z));
    }

    public static void demo_3() {
        System.out.println("=== 1. ФУНКЦИЯ ===");
        List<String> strings1 = Arrays.asList("qwerty", "asdfg", "zx");
        List<Integer> lengths = ListUtils.map(strings1, s -> s.length());
        System.out.println("1.1 Длины строк: " + lengths);

        List<Integer> numbers1 = Arrays.asList(1, -3, 7);
        List<Integer> absNumbers = ListUtils.map(numbers1, n -> Math.abs(n));
        System.out.println("1.2 Модули чисел: " + absNumbers);

        List<int[]> arrays1 = Arrays.asList(
                new int[]{1, 5, 3},
                new int[]{-10, -2, -5},
                new int[]{42, 7}
        );
        List<Integer> maxValues = ListUtils.map(arrays1, arr -> {
            int max = arr[0];
            for (int v : arr) {
                if (v > max) max = v;
            }
            return max;
        });
        System.out.println("1.3 Максимумы массивов: " + maxValues);


        System.out.println("\n=== 2. ФИЛЬТР ===");
        List<String> strings2 = Arrays.asList("qwerty", "asdfg", "zx");
        List<String> longStrings = ListUtils.filter(strings2, s -> s.length() >= 3);
        System.out.println("2.1 Строки >= 3 символов: " + longStrings);

        List<Integer> numbers2 = Arrays.asList(1, -3, 7);
        List<Integer> nonPositive = ListUtils.filter(numbers2, n -> n <= 0);
        System.out.println("2.2 Без положительных чисел: " + nonPositive);

        List<int[]> arrays2 = Arrays.asList(
                new int[]{-1, -5, 0},
                new int[]{-3, 2, -4},
                new int[]{-10, -20}
        );
        List<int[]> noPositiveArrays = ListUtils.filter(arrays2, arr -> {
            for (int v : arr) {
                if (v > 0) return false;
            }
            return true;
        });
        System.out.print("2.3 Массивы без положительных элементов: ");
        for (int[] arr : noPositiveArrays) {
            System.out.print(Arrays.toString(arr) + " ");
        }
        System.out.println();


        System.out.println("\n=== 3. СОКРАЩЕНИЕ ===");
        List<String> strings3 = Arrays.asList("qwerty", "asdfg", "zx");
        String concatenated = ListUtils.reduce(strings3, "", (acc, s) -> acc + s);
        System.out.println("3.1 Общая строка: " + concatenated);

        List<Integer> numbers3 = Arrays.asList(1, -3, 7);
        Integer sum = ListUtils.reduce(numbers3, 0, (acc, n) -> acc + n);
        System.out.println("3.2 Сумма чисел: " + sum);

        List<List<Integer>> listOfLists = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5),
                Arrays.asList(6, 7, 8, 9)
        );
        List<Integer> sizes = ListUtils.map(listOfLists, subList -> subList.size());
        Integer totalElements = ListUtils.reduce(sizes, 0, (acc, size) -> acc + size);
        System.out.println("3.3 Всего элементов во вложенных списках: " + totalElements);

        List<Integer> emptyList = new ArrayList<>();
        Integer emptySum = ListUtils.reduce(emptyList, 0, (acc, n) -> acc + n);
        System.out.println("3.3+ Пустой список (безопасный результат): " + emptySum);


        System.out.println("\n=== 4. КОЛЛЕКЦИОНИРОВАНИЕ ===");
        List<Integer> numbers4 = Arrays.asList(1, -3, 7);
        List<List<Integer>> partitioned = ListUtils.collect(
                numbers4,
                () -> {
                    List<List<Integer>> lists = new ArrayList<>();
                    lists.add(new ArrayList<>());
                    lists.add(new ArrayList<>());
                    return lists;
                },
                (lists, num) -> {
                    if (num > 0) {
                        lists.get(0).add(num);
                    } else if (num < 0) {
                        lists.get(1).add(num);
                    }
                }
        );
        System.out.println("4.1 Положительные и отрицательные: " + partitioned);

        List<String> strings4_2 = Arrays.asList("qwerty", "asdfg", "zx", "qw");
        Map<Integer, List<String>> groupedMap = ListUtils.collect(
                strings4_2,
                () -> new HashMap<>(),
                (map, str) -> map.computeIfAbsent(str.length(), k -> new ArrayList<>()).add(str)
        );
        List<List<String>> groupedByLength = new ArrayList<>(groupedMap.values());
        System.out.println("4.2 Подсписки строк одинаковой длины: " + groupedByLength);

        List<String> strings4_3 = Arrays.asList("qwerty", "asdfg", "qwerty", "qw");
        Set<String> uniqueSet = ListUtils.collect(
                strings4_3,
                () -> new HashSet<>(),
                (set, str) -> set.add(str)
        );
        System.out.println("4.3 Набор без дубликатов (Set): " + uniqueSet);
    }
}