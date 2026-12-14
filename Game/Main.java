package Game;

import java.util.ArrayList;
import java.util.Random;

// Главный класс программы: демонстрация работы с классом Game_item
// (массив объектов, ArrayList из ссылок на объекты, случайный лут из сундука)
public class Main {
    public static void main(String[] args) {

        // 1. Обычный массив объектов
        // new Game_item[3] создаёт только 3 пустые ячейки (null), конструкторы НЕ вызываются
        Game_item[] arr = new Game_item[3];

        // Конструктор вызывается при каждом new Game_item(...), то есть 3 раза
        arr[0] = new Game_item(1, 25);
        arr[1] = new Game_item(2, 75);
        arr[2] = new Game_item(3, 95);

        // Обращаемся к объектам и вызываем методы
        System.out.println("Обычный массив:");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i].getItem_category() + " / " + arr[i].getItem_rarity());
        }
        arr[0].setItem_power(60);  // использование сеттера
        System.out.println(arr[0]);

        // 2. Массив ArrayList из ссылок на объекты
        // Память резервируем заранее: вместимость 5 (сам список пока пустой, объектов нет)
        ArrayList<Game_item> list = new ArrayList<>(5);

        // Конструктор вызывается при каждом new Game_item(...), перед добавлением в список
        list.add(new Game_item(1, 10));
        list.add(new Game_item(2, 55));
        list.add(new Game_item(3, 70));
        list.add(new Game_item(4, 100));

        // Вызываем методы для элементов списка
        System.out.println("ArrayList:");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i).getItem_rarity());
        }
        list.get(1).setItem_power(99);
        System.out.println(list.get(1));

        // 3. Случайный лут из сундука
        Random random = new Random();

        System.out.println("Случайный лут из сундука");
        Game_item[] choice = new Game_item[5];

        for (int i = 0; i < choice.length; i++) {
            // случайный тип от 1 до 4: nextInt(4) даёт 0..3, плюс 1 = 1..4
            int randomType = random.nextInt(4) + 1;
            // случайная сила от 1 до 100: nextInt(100) даёт 0..99, плюс 1 = 1..100
            int randomPower = random.nextInt(100) + 1;

            choice[i] = new Game_item(randomType, randomPower);
            System.out.println("Выпал предмет " + (i + 1) + ": " + choice[i]);
        }
    }
}