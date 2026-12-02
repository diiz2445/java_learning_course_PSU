package org.example;

/**
 * Задание 1, задача 3. Имя.
 * Описывается тремя параметрами: Фамилия, Личное имя, Отчество.
 * Может быть приведено к строке: "Фамилия Имя Отчество".
 * Если какой-то параметр не задан (null) — он не участвует в выводе.
 */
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

    public String getSurname() {
        return surname;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getPatronymic() {
        return patronymic;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (surname != null) {
            sb.append(surname);
        }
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