package org.example;

/**
 * Вспомогательный класс — Путь к другому городу.
 * Содержит город назначения и стоимость поездки.
 */
public class Path {
    private final City target;
    private final int cost;

    public Path(City target, int cost) {
        this.target = target;
        this.cost = cost;
    }

    public City getTarget() {
        return target;
    }

    public int getCost() {
        return cost;
    }

    @Override
    public String toString() {
        return target.getName() + ":" + cost;
    }
}