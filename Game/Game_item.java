package Game;
// Класс - структурный ссылочный тип данных

/* Модификации доступа
    public "+" - можно обращаться везде, из любого класса (доступны всем)
    protected "#" - можно обращаться только потомкам данного класса (наследникам)
    private "-" - можно обращаться только внутри данного класса
 */

import java.util.ArrayList;

// Игровой предмет (RPG)
// Класс описывает предмет из инвентаря игрока: оружие, броню, зелье или свиток.
// Поля: тип предмета (1..4) и сила предмета (1..100), оба поля приватные.
// Категория (экипировка / расходуемый) и редкость вычисляются из полей и отдельно не хранятся.
// В классе есть: конструкторы (без параметров и с параметрами), геттеры и сеттеры с проверкой
// данных (при неверном значении бросается IllegalArgumentException), а также переопределённые
// методы toString (вывод в виде строки), equals (сравнение по содержимому) и hashCode.
public class Game_item {

    // Можно хранить дополнительную информацию (к примеру: для `PLANET` — массу и радиус, для `STATUS` — код ошибки)

    private int Item_type, Item_power;   // Тип предмета (1 - оружие, 2 - броня, 3 - зелье, 4 - свиток) и сила предмета

    // Конструктор
    /// Метод инициализирует объект с переданными данными.
    /// @param item_type1 - переданный тип предмета
    /// @param item_power1 - переданная сила предмета
    public Game_item(int item_type1, int item_power1){
        setItem_type(item_type1);
        setItem_power(item_power1);
    }

    // Конструктор
    /// Метод инициализирует объект без переданных данных
    public Game_item(){
        Item_type = 1;
        Item_power = 1;
    }

    // Сеттер для типа предмета
    /// Метод записывает данные о типе в объект (приватное поле), если данные переданы корректно
    /// Метод может кинуть исключение типа IllegalArgumentException, если переданное значение не в диапазоне 1..4
    /// @param Item_type1 - переданные данные о типе предмета
    public void setItem_type(int Item_type1){
        if ((Item_type1 < 1) || (Item_type1 > 4)){
            throw new IllegalArgumentException("Ошибка: Тип предмета должен быть от 1 до 4");
        }
        this.Item_type = Item_type1;
    }

    // Сеттер для силы предмета
    /// Метод записывает данные о силе предмета в объект, если данные переданы корректно
    /// Метод может кинуть исключение типа IllegalArgumentException, если переданное значение не в диапазоне 1..100
    /// @param Item_power1 - переданные данные о силе предмета
    public void setItem_power(int Item_power1){
        if ((Item_power1 < 1) || (Item_power1 > 100)){
            throw new IllegalArgumentException("Ошибка: Сила предмета должна быть от 1 до 100");
        }
        this.Item_power = Item_power1;
    }

    // Геттер для типа предмета
    /// Метод при вызове возвращает значение типа предмета (полезно для копирования данных)
    public int getItem_type(){ return Item_type; }

    // Геттер для силы предмета
    /// Метод при вызове возвращает значение силы предмета
    public int getItem_power(){ return Item_power; }

    // Геттер для категории предмета
    /// Метод при вызове возвращает категорию предмета
    public String getItem_category(){
        // Если оружие или броня, то экипировка
        if (Item_type == 1 || Item_type == 2){
            return "Экипировка";
        }
        // Иначе расходуемый предмет
        else{
            return "Расходуемый";
        }
    }

    // Геттер для редкости предмета (зависит от силы)
    /// Метод при вызове возвращает редкость предмета
    public String getItem_rarity(){
        if (Item_power <= 20)      return "Обычный";
        else if (Item_power <= 50) return "Редкий";
        else if (Item_power <= 80) return "Эпический";
        else                       return "Легендарный";
    }

    // Преобразование данных в строку для чтения данных в строковом виде
    /// Метод при вызове возвращает строку с данными о предмете
    @Override
    public String toString(){
        String Item_type1 = "";
        switch (this.Item_type){
            case 1: Item_type1 = "Оружие"; break;
            case 2: Item_type1 = "Броня";  break;
            case 3: Item_type1 = "Зелье";  break;
            case 4: Item_type1 = "Свиток"; break;
        }

        String Category1 = getItem_category();
        String Rarity1 = getItem_rarity();

        return String.format("Предмет %s; Категория %s; Редкость %s; Сила %d;",
                Item_type1, Category1, Rarity1, Item_power);
    }

    // Сравнение объектов по содержимому (аналог оператора ==)
    /// Метод возвращает true, если тип и сила предметов совпадают
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Game_item other = (Game_item) o;
        return Item_type == other.Item_type && Item_power == other.Item_power;
    }
}