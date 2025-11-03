package ru.university.lab2;

public class Artist {
    private String name;

    public Artist(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Artist{" + "name='" + name + '\'' + '}';
    }
}