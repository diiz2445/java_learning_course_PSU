package org.example;

/**
 * Задание 1, задача 2 + Задание 2, задача 2. Человек.
 * Описывается Именем (Name) и Ростом (int).
 * Может возвращать текстовое представление вида "Name, рост: height".
 * Имя задаётся через сущность Name (задача 1.3).
 */
public class Person {
    private final Name name;
    private final int height;

    public Person(Name name, int height) {
        this.name = name;
        this.height = height;
    }

    public Name getName() {
        return name;
    }

    public int getHeight() {
        return height;
    }

    @Override
    public String toString() {
        return name + ", рост: " + height;
    }
}