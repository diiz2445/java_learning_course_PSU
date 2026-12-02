package org.example;

import java.util.ArrayList;
import java.util.List;

/**
 * Задание 3, задача 3 + Задание 4, задача 8. Город.
 * Имеет название и набор путей к другим городам (с указанием стоимости).
 * Может быть создан только с названием, либо с названием и списком путей.
 */
public class City {
    private final String name;
    private final List<Path> paths;

    public City(String name) {
        this.name = name;
        this.paths = new ArrayList<>();
    }

    public City(String name, List<Path> paths) {
        this.name = name;
        this.paths = new ArrayList<>(paths);
    }

    public String getName() {
        return name;
    }

    public List<Path> getPaths() {
        return paths;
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