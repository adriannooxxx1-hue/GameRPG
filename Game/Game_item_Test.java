package Game;

// Тесты класса Game_item: проверяют конструкторы, геттеры, сеттеры, вычисляемые методы,
// toString, equals и выброс исключений при неверных данных.
// Запускать с флагом -ea, иначе assert ничего не проверяет.
public class Game_item_Test {
    public static void asserts() {

        // 1. Проверка конструктора по умолчанию
        // Проверяет, что объект без переданных данных получает тип 1 и силу 1
        Game_item item0 = new Game_item();
        assert item0.getItem_type() == 1 : "Ошибка: Неверный тип по умолчанию";
        assert item0.getItem_power() == 1 : "Ошибка: Неверная сила по умолчанию";

        // 2. Проверка конструктора с параметрами (Оружие, сила 10)
        // Проверяет, что переданные данные записались в поля, а геттеры категории
        // и редкости дают верный результат (оружие -> Экипировка, сила 10 -> Обычный)
        Game_item item1 = new Game_item(1, 10);
        assert item1.getItem_type() == 1 : "Ошибка: Неверный тип предмета";
        assert item1.getItem_power() == 10 : "Ошибка: Неверная сила предмета";
        assert "Экипировка".equals(item1.getItem_category()) : "Ошибка: Неверная категория предмета";
        assert "Обычный".equals(item1.getItem_rarity()) : "Ошибка: Неверная редкость предмета";

        // 3. Проверка второго предмета (Зелье, сила 65)
        // Проверяет другую ветку вычислений: зелье -> Расходуемый, сила 65 -> Эпический
        Game_item item2 = new Game_item(3, 65);
        assert item2.getItem_type() == 3 : "Ошибка: Неверный тип предмета";
        assert item2.getItem_power() == 65 : "Ошибка: Неверная сила предмета";
        assert "Расходуемый".equals(item2.getItem_category()) : "Ошибка: Неверная категория предмета";
        assert "Эпический".equals(item2.getItem_rarity()) : "Ошибка: Неверная редкость предмета";

        // 4. Проверка сеттеров и остальных уровней редкости
        // Проверяет, что сеттеры меняют значения полей, а редкость пересчитывается
        // после изменения силы (35 -> Редкий, 95 -> Легендарный)
        item1.setItem_type(2);
        assert item1.getItem_type() == 2 : "Ошибка: Сеттер не изменил тип";

        item2.setItem_power(35);
        assert item2.getItem_power() == 35 : "Ошибка: Сеттер не изменил силу";
        assert "Редкий".equals(item2.getItem_rarity()) : "Ошибка: Неверная редкость (должна быть Редкий)";

        item2.setItem_power(95);
        assert "Легендарный".equals(item2.getItem_rarity()) : "Ошибка: Неверная редкость (должна быть Легендарный)";

        // 5. Проверка метода toString()
        // Проверяет, что строковое представление предмета собирается в нужном формате
        assert "Предмет Зелье; Категория Расходуемый; Редкость Легендарный; Сила 95;".equals(item2.toString())
                : "Ошибка: Неверный возврат строки toString";

        // 6. Проверка выброса исключений при неверных данных
        // Проверяет, что сеттеры не принимают значения вне допустимого диапазона
        // и бросают IllegalArgumentException (тип 1..4, сила 1..100)
        boolean errorCaught = false;
        try {
            item1.setItem_type(5); // Неверный тип (> 4)
        } catch (IllegalArgumentException e) {
            errorCaught = true;
        }
        assert errorCaught : "Ошибка: Исключение для неверного типа не сработало";

        errorCaught = false;
        try {
            item1.setItem_power(150); // Неверная сила (> 100)
        } catch (IllegalArgumentException e) {
            errorCaught = true;
        }
        assert errorCaught : "Ошибка: Исключение для неверной силы не сработало";

        // 7. Проверка equals
        // Проверяет, что equals сравнивает объекты по содержимому, а не по ссылкам:
        // одинаковые данные -> true, но объекты разные (a != b); разные данные -> false
        Game_item a = new Game_item(1, 10);
        Game_item b = new Game_item(1, 10);
        assert a.equals(b) : "Ошибка: equals должен вернуть true";
        assert a != b : "Ошибка: это разные объекты";
        assert !a.equals(new Game_item(2, 10)) : "Ошибка: equals должен вернуть false";

        // 8. Проверка исключения в конструкторе
        // Проверяет, что конструктор с параметрами тоже проверяет данные
        // (он вызывает сеттеры) и бросает исключение при неверном типе
        errorCaught = false;
        try {
            new Game_item(0, 5); // Неверный тип (< 1)
        } catch (IllegalArgumentException e) {
            errorCaught = true;
        }
        assert errorCaught : "Ошибка: конструктор не бросил исключение";

        System.out.println("Все тесты успешно пройдены!");
    }

    public static void main(String[] args) {
        asserts();
    }

}