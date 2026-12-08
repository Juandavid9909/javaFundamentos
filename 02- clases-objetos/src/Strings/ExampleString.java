package Strings;

public class ExampleString {
    public static void main(String [] args) {
        String name = "Gabriel";
        String name2 = "Gabriel";

        System.out.println(name == name2); // true

        String name3 = new String("Gabriel");

        System.out.println(name3 == name); // false porque no usó el Pool String

        System.out.println(name.toUpperCase());
        System.out.println(name);

        Person person = new Person("Gabriel", "Chaldu");

        person.toString();
    }
}
