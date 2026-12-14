package Game;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class file {

    // Метод сохранения массива объектов в текстовый файл
    public static void saveToFile(Game_item[] items, String filename) {
        try (PrintWriter writer = new PrintWriter(filename)) {
            for (int i = 0; i < items.length; i++) {
                // Записываем поля объекта через разделитель ";"
                writer.println(items[i].getItem_type() + ";" + items[i].getItem_power());
            }
            System.out.println("Данные успешно сохранены в файл: " + filename);
        } catch (FileNotFoundException e) {
            System.out.println("Ошибка при создании файла: " + e.getMessage());
        }
    }

    // Метод загрузки объектов из текстового файла
    public static Game_item[] loadFromFile(String filename, int count) {
        Game_item[] loadedItems = new Game_item[count];
        try (Scanner scanner = new Scanner(new File(filename))) {
            int index = 0;
            while (scanner.hasNextLine() && index < count) {
                String line = scanner.nextLine();      // Читаем строку, например "2;65"
                String[] parts = line.split(";");      // Разбиваем по ";" на ["2", "65"]

                int type = Integer.parseInt(parts[0]); // Переводим текст в число
                int power = Integer.parseInt(parts[1]);

                loadedItems[index] = new Game_item(type, power); // Восстанавливаем объект
                index++;
            }
            System.out.println("Данные успешно загружены из файла: " + filename);
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден: " + e.getMessage());
        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Ошибка формата данных в файле: " + e.getMessage());
        }
        return loadedItems;
    }

    public static void main(String[] args) {
        String fileName = "items.txt";

        // 1. Создаём исходный массив предметов
        Game_item[] originalItems = new Game_item[3];
        originalItems[0] = new Game_item(1, 25); // Редкое оружие
        originalItems[1] = new Game_item(2, 75); // Эпическая броня
        originalItems[2] = new Game_item(3, 95); // Легендарное зелье

        System.out.println("Исходные объекты");
        for (Game_item item : originalItems) {
            System.out.println(item);
        }

        // 2. Сохраняем состояние объектов в файл
        saveToFile(originalItems, fileName);

        // 3. Загружаем объекты из файла в новый массив
        Game_item[] restoredItems = loadFromFile(fileName, originalItems.length);

        System.out.println("\nЗагруженные из файла объекты");
        for (Game_item item : restoredItems) {
            System.out.println(item);
        }
    }
}
