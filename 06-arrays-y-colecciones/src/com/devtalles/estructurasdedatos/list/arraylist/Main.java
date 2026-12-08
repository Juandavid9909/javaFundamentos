package com.devtalles.estructurasdedatos.list.arraylist;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main(String[] args) {
        List<String> students = new ArrayList<>();

        students.add("Ana");
        students.add("María");
        students.add("Gabriel");
        students.add("Fernando");

        // Agregar valor en 1 índice específico O(n)
        students.add(2, "Juan");

        System.out.println(students);

        // Obtener elementos O(1)
        System.out.println(students.get(0));

        // Eliminar elementos O(n)
        System.out.println(students.remove(1));

        System.out.println(students);

        // Cambia el valor O(n)
        System.out.println(students.set(0, "Marcelo"));

        // O(n)
        System.out.println(students);

        System.out.println(students.contains("Gabriel"));
    }
}
