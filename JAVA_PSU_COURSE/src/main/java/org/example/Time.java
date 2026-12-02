package org.example;

/**
 * Задание 1.4 / 4.4 / 5.5. Время.
 * Описывает текущее время суток в 24-часовом формате через число секунд от начала суток.
 * Умеет возвращать час, минуту, секунду.
 */
public class Time {
    private final int totalSeconds;

    /**
     * Создание через количество секунд с начала суток.
     */
    public Time(int totalSeconds) {
        this.totalSeconds = totalSeconds % (24 * 3600);
    }

    /**
     * Создание через часы, минуты, секунды.
     */
    public Time(int hours, int minutes, int seconds) {
        this(hours * 3600 + minutes * 60 + seconds);
    }

    public int getHour() {
        return totalSeconds / 3600;
    }

    public int getMinute() {
        return (totalSeconds % 3600) / 60;
    }

    public int getSecond() {
        return totalSeconds % 60;
    }

    @Override
    public String toString() {
        return String.format("%d:%02d:%02d", getHour(), getMinute(), getSecond());
    }
}