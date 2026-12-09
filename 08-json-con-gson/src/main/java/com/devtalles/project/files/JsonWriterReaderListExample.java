package com.devtalles.project.files;

import com.devtalles.project.Person;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class JsonWriterReaderListExample {
    static void main(String[] args) {
        Person person = new Person("Juan", 25, true);

        Gson gson = new Gson();

        List<Person> people = new ArrayList<>();

        try(FileReader reader = new FileReader("Person.json")) {
            Type listType = new TypeToken<List<Person>>() {}.getType();
            people = gson.fromJson(reader, listType);
        }
        catch(IOException e) {
            System.out.println(e.getMessage());
        }

        for(Person person1 : people) {
            System.out.println("Nombre: " + person1.getName());
            System.out.println("Edad: " + person1.getAge());
            System.out.println("Is student: " + person1.isStudent());
            System.out.println("___________________");
        }

        people.add(new Person("Fernando Gabriel", 35, false));

        try(FileWriter writer = new FileWriter("Person.json")) {
            gson.toJson(people, writer);

            System.out.println("La persona fue guardada con éxito!!!");
        }
        catch(IOException e) {
            System.out.println(e.getMessage());
        }

        try(FileReader reader = new FileReader("Person.json")) {
            Type listType = new TypeToken<List<Person>>() {}.getType();
            people = gson.fromJson(reader, listType);
        }
        catch(IOException e) {
            System.out.println(e.getMessage());
        }

        for(Person person1 : people) {
            System.out.println("Nombre: " + person1.getName());
            System.out.println("Edad: " + person1.getAge());
            System.out.println("Is student: " + person1.isStudent());
            System.out.println("___________________");
        }
    }
}
