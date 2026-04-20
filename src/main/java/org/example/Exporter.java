package org.example;
import java.util.ArrayList;
import java.util.List;

    public class Exporter {
       final ExporterConfiguration config;
       final List<Student> lista;

        public Exporter(ExporterConfiguration config, List<Student> lista) {
            this.config = config;
            this.lista = new ArrayList<>(lista); ///creeaza o lista noua in care salveaza lista veche
        }

        public void export() {
            System.out.println("Se exporta fisierul cu numele: " + config.numeFisier);
            System.out.println("Titlu document: " + config.titlu);

            for (Student s : lista) {
                System.out.println(s);
            }

            System.out.println("Exportul in " + config.numeFisier + " a fost finalizat cu succes");
        }
    }

