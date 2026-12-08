package com.devtalles.exception.personalizada.checked;

public class AgeValidator {
    static void main(String[] args) {
        Person person = null;

        try {
            person = Person.createPerson("Juan", 25);

            System.out.println(person.toString());
        }
        catch(AgeValidationException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Fin");
    }
}
