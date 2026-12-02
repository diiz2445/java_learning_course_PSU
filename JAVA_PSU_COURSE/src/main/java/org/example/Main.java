package org.example;

import java.util.Arrays;

/**
 * Лабораторная работа №2. Вариант 2.
 * Главный метод main — демонстрация всех классов и методов.
 *
 * Задания:
 *   1.2 — Человек
 *   1.3 — Имя
 *   2.2 — Человек с именем
 *   3.3 — Города
 *   4.8 — Создаем Города (модификация)
 *   5.5 — Сколько сейчас времени? (модификация Время)
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("  Лабораторная работа №2  |  Вариант 2");
        System.out.println("===========================================\n");

        // ========== Задание 1.2 + 2.2. Человек с именем ==========
        System.out.println("--- Задание 1.2 / 2.2. Человек ---\n");

        Name kleopatra = new Name("Клеопатра");
        Name pushkin = new Name("Пушкин", "Александр", "Сергеевич");
        Name mayakovsky = new Name("Маяковский", "Владимир", null);

        Person p1 = new Person(kleopatra, 152);
        Person p2 = new Person(pushkin, 167);
        Person p3 = new Person(mayakovsky, 189);

        System.out.println("  " + p1);
        System.out.println("  " + p2);
        System.out.println("  " + p3);
        System.out.println();

        // ========== Задание 1.3. Имя (продемонстрировано выше, но покажем отдельно) ==========
        System.out.println("--- Задание 1.3. Имя (текстовое представление) ---\n");
        System.out.println("  «" + kleopatra + "»");
        System.out.println("  «" + pushkin + "»");
        System.out.println("  «" + mayakovsky + "»");
        System.out.println();

        // ========== Задание 3.3 / 4.8. Города ==========
        System.out.println("--- Задание 3.3 / 4.8. Города ---\n");

        City moscow = new City("Москва");
        City spb = new City("Санкт-Петербург");
        City kazan = new City("Казань");
        City novgorod = new City("Новгород");
        City pskov = new City("Псков");

        // Пути между городами
        moscow.addPath(spb, 700);
        moscow.addPath(kazan, 800);
        moscow.addPath(novgorod, 500);

        spb.addPath(moscow, 700);
        spb.addPath(pskov, 300);
        spb.addPath(novgorod, 200);

        kazan.addPath(moscow, 800);

        novgorod.addPath(moscow, 500);
        novgorod.addPath(spb, 200);
        novgorod.addPath(pskov, 150);

        pskov.addPath(spb, 300);
        pskov.addPath(novgorod, 150);

        System.out.println("  " + moscow);
        System.out.println("  " + spb);
        System.out.println("  " + kazan);
        System.out.println("  " + novgorod);
        System.out.println("  " + pskov);
        System.out.println();

        // Демонстрация создания города через конструктор с набором путей (Задание 4.8)
        System.out.println("--- Задание 4.8. Создание города с путями через конструктор ---\n");
        City ekb = new City("Екатеринбург", Arrays.asList(
                new Path(kazan, 900),
                new Path(moscow, 1500)
        ));
        System.out.println("  " + ekb);
        System.out.println();

        // ========== Задание 5.5. Сколько сейчас времени? ==========
        System.out.println("--- Задание 5.5. Сколько сейчас времени? ---\n");

        Time t1 = new Time(34056);
        System.out.println("  Время 34056 с -> " + t1
                + "  (часов: " + t1.getHour()
                + ", минут: " + t1.getMinute()
                + ", секунд: " + t1.getSecond() + ")");

        Time t2 = new Time(4532);
        System.out.println("  Время 4532 с  -> " + t2
                + "  (часов: " + t2.getHour()
                + ", минут: " + t2.getMinute()
                + ", секунд: " + t2.getSecond() + ")");

        Time t3 = new Time(123);
        System.out.println("  Время 123 с   -> " + t3
                + "  (часов: " + t3.getHour()
                + ", минут: " + t3.getMinute()
                + ", секунд: " + t3.getSecond() + ")");
        System.out.println();

        // ========== Дополнительная демонстрация Time ==========
        System.out.println("--- Доп. демонстрация Time из Задания 1.4 ---\n");
        System.out.println("  10 сек     -> " + new Time(10));
        System.out.println("  10000 сек  -> " + new Time(10000));
        System.out.println("  100000 сек -> " + new Time(100000));
        System.out.println("  2ч 3мин 5с -> " + new Time(2, 3, 5));
        System.out.println();

        System.out.println("===========================================");
        System.out.println("  Демонстрация завершена.");
        System.out.println("===========================================");
    }
}