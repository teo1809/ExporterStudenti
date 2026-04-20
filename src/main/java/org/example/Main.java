package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Student> lista = new ArrayList<>();
        lista.add(new Student("0123", "Andreea", "Popescu", "221"));
        lista.add(new Student("4567", "Maria", "Ionescu", "212"));

        ExporterConfiguration conf1 = new ExporterConfiguration("Lista1.csv","Lista1");
        Exporter e1 = new Exporter(conf1, lista);

lista.add(new Student("9103", "Andrei", "Traian", "211"));

        ExporterConfiguration conf2 = new ExporterConfiguration("Lista2.csv","Lista2");
        Exporter e2 = new Exporter(conf2, lista);

        e1.export();
        e2.export();
    }
}