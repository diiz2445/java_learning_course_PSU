# Бизгаймер Александр
**Группа:** ИБАС  
**Лабораторная работа №2**  
**Вариант:** 2

---

## Задание 1. Объекты

### Задача 2 (№2). Человек

**Текст задачи**

Создайте сущность Человек, которая описывается:
- Имя: строка
- Рост: целое число

Может возвращать текстовое представление вида "Name, рост: height", где Name и height — это переменная с именем и ростом.

Необходимо создать и вывести на экран следующих людей:
- Человек с именем "Клеопатра" и ростом 152
- Человек с именем "Пушкин" и ростом 167
- Человек с именем "Владимир" и ростом 189

**Алгоритм решения**

1. Создать класс `Person` с двумя полями: `Name name` и `int height`.
2. Реализовать конструктор, принимающий `Name` и `int height`.
3. Переопределить `toString()` для форматирования в виде "Name, рост: height".
4. В `main` создать три экземпляра с заданными параметрами и вывести их.

```java
public class Person {
    private final Name name;
    private final int height;

    public Person(Name name, int height) {
        this.name = name;
        this.height = height;
    }

    @Override
    public String toString() {
        return name + ", рост: " + height;
    }
}
```

---

### Задача 3 (№3). Имя

**Текст задачи**

Создайте сущность Имя, которая описывается тремя параметрами: Фамилия, Личное имя, Отчество. Имя может быть приведено к строковому виду, включающему традиционное представление всех трех параметров: "Фамилия Имя Отчество" (например "Иванов Иван Иванович"). Необходимо предусмотреть возможность того, что какой-либо из параметров может быть не задан, и в этом случае он не учитывается при приведении к текстовому виду.

Необходимо создать следующие имена:
- Клеопатра
- Пушкин Александр Сергеевич
- Маяковский Владимир

**Алгоритм решения**

1. Создать класс `Name` с полями `String surname`, `String firstName`, `String patronymic`.
2. Реализовать три конструктора: только имя; имя + фамилия; фамилия + имя + отчество.
3. В `toString()` последовательно добавлять ненулевые поля с пробелами.
4. Создать три экземпляра с заданными параметрами и вывести их.

```java
public class Name {
    private final String surname;
    private final String firstName;
    private final String patronymic;

    public Name(String firstName) {
        this(null, firstName, null);
    }

    public Name(String firstName, String surname) {
        this(surname, firstName, null);
    }

    public Name(String surname, String firstName, String patronymic) {
        this.surname = surname;
        this.firstName = firstName;
        this.patronymic = patronymic;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (surname != null) sb.append(surname);
        if (firstName != null) {
            if (sb.length() > 0) sb.append(" ");
            sb.append(firstName);
        }
        if (patronymic != null) {
            if (sb.length() > 0) sb.append(" ");
            sb.append(patronymic);
        }
        return sb.toString().trim();
    }
}
```

---

## Задание 2. Объекты-части

### Задача 2 (№2). Человек с именем

**Текст задачи**

Объедините сущности Человек из задачи 1.2 и Имя из задачи 1.3 таким образом, чтобы имя человека задавалось с использованием сущности 1.3, а не строки.

Необходимо объединить ранее созданные объекты имен и людей, с получением:
- Человека с Именем Клеопатра и ростом 152
- Человека с Именем Пушкин Александр Сергеевич и ростом 167
- Человека с Именем Маяковский Владимир и ростом 189

**Алгоритм решения**

1. В классе `Person` заменить поле `String name` на поле `Name name`.
2. Конструктор принимает `Name` (сущность из задачи 1.3) и `int height`.
3. `toString()` вызывает `name.toString()` для получения текстового имени.
4. Создать объекты `Name` с различным набором параметров, затем передать их в конструктор `Person`.

```java
// Имена (Задача 1.3)
Name kleopatra = new Name("Клеопатра");
Name pushkin = new Name("Пушкин", "Александр", "Сергеевич");
Name mayakovsky = new Name("Маяковский", "Владимир", null);

// Люди (Задача 1.2 + 2.2)
Person p1 = new Person(kleopatra, 152);
Person p2 = new Person(pushkin, 167);
Person p3 = new Person(mayakovsky, 189);
```

---

## Задание 3. Коллекции

### Задача 3 (№3). Города

**Текст задачи**

Создайте сущность Город, которая будет представлять собой точку на карте со следующими характеристиками:
- Название города
- Набор путей к следующим городам, где путь представляет собой сочетание Города и стоимости поездки в него.

Кроме того, Город может возвращать текстовое представление в виде названия города и списка связанных с ним городов (в виде пары: "название:стоимость").

Используя разработанную сущность, реализуйте схему, представленную на рисунке 2.

**Алгоритм решения**

1. Создать класс `Path` со свойствами: `City target`, `int cost`.
2. Создать класс `City` со свойствами: `String name`, `List<Path> paths`.
3. Реализовать метод `addPath(City target, int cost)`.
4. В `toString()` выводить название и список путей.
5. Создать 5 городов (Москва, Санкт-Петербург, Казань, Новгород, Псков) и соединить их путями.

```java
// Вспомогательный класс
public class Path {
    private final City target;
    private final int cost;

    public Path(City target, int cost) {
        this.target = target;
        this.cost = cost;
    }

    public City getTarget() { return target; }
    public int getCost() { return cost; }
}

// Основной класс
public class City {
    private final String name;
    private final List<Path> paths;

    public City(String name) {
        this.name = name;
        this.paths = new ArrayList<>();
    }

    public void addPath(City target, int cost) {
        paths.add(new Path(target, cost));
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(name);
        if (!paths.isEmpty()) {
            sb.append(" -> [");
            for (int i = 0; i < paths.size(); i++) {
                if (i > 0) sb.append(", ");
                sb.append(paths.get(i).getTarget().getName())
                  .append(":").append(paths.get(i).getCost());
            }
            sb.append("]");
        }
        return sb.toString();
    }
}
```

---

## Задание 4. Конструкторы

### Задача 8 (№8). Создаем Города

**Текст задачи**

Измените сущность Город из задачи 3.3. Новые требования включают:
- Город можно создать указав только название
- Город можно создать указав название и набор связанных с ним городов и стоимостей путей к ним

**Алгоритм решения**

1. Добавить в класс `City` второй конструктор, принимающий `String name` и `List<Path> paths`.
2. Первый конструктор (только название) остаётся без изменений.
3. Продемонстрировать оба способа создания города.

```java
// Конструктор 1 — только название
City moscow = new City("Москва");

// Конструктор 2 — название + набор путей
City ekb = new City("Екатеринбург", Arrays.asList(
    new Path(kazan, 900),
    new Path(moscow, 1500)
));
```

---

## Задание 5. Методы

### Задача 5 (№5). Сколько сейчас времени?

**Текст задачи**

Измените сущность Время из задачи 4.4. Добавьте ей возможность возвращать следующие сведения:
- Какой сейчас час (целое число)
- Сколько минут прошло с начала текущего часа (целое число)
- Сколько секунд прошло с начала текущей минуты (целое число)

Необходимо выполнить следующие задачи:
1. Вывести на экран сколько часов соответствует времени 34056
2. Вывести на экран сколько минут соответствует времени 4532
3. Вывести на экран сколько секунд соответствует времени 123

**Алгоритм решения**

1. Создать класс `Time`, хранящий общее количество секунд с начала суток (с приведением к диапазону 0–86399).
2. Реализовать два конструктора: `(int totalSeconds)` и `(int hours, int minutes, int seconds)`.
3. Реализовать методы:
   - `getHour()` = `totalSeconds / 3600`
   - `getMinute()` = `(totalSeconds % 3600) / 60`
   - `getSecond()` = `totalSeconds % 60`
4. `toString()` возвращает формат "Ч:ММ:СС".
5. Вызвать методы для указанных значений.

```java
public class Time {
    private final int totalSeconds;

    public Time(int totalSeconds) {
        this.totalSeconds = totalSeconds % (24 * 3600);
    }

    public Time(int hours, int minutes, int seconds) {
        this(hours * 3600 + minutes * 60 + seconds);
    }

    public int getHour() { return totalSeconds / 3600; }
    public int getMinute() { return (totalSeconds % 3600) / 60; }
    public int getSecond() { return totalSeconds % 60; }

    @Override
    public String toString() {
        return String.format("%d:%02d:%02d", getHour(), getMinute(), getSecond());
    }
}

// Демонстрация
Time t1 = new Time(34056);
System.out.println("Время 34056 с -> " + t1
    + "  (часов: " + t1.getHour()
    + ", минут: " + t1.getMinute()
    + ", секунд: " + t1.getSecond() + ")");
```