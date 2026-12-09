package com.devtalles.project;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main(String[] args) {
        Person person = Person.builder().name("Juan").age(27).lastName("David").build();
        System.out.println(person);
    }
}
