package com.devtalles.estructurasdedatos.list.equals;

public class ExampleEquals {
    static void main(String[] args) {
        Integer numberA = 100;
        Integer numberB = 100;

        System.out.println(numberB == numberA); // Posición en memoria, hasta 127 mantiene los valores, no para valores mayores
        System.out.println(numberB.equals(numberA)); // Valor de la variable
    }
}
