package HouseExample;

public class MainApp {
    static void main(String[] args) {
        System.out.println("¡Hola mundo!");

        // MainApp mainApp = new MainApp(); // Si no es un método estático
        // mainApp.sayHello();

        MainApp.sayHello(); //Si es un método estático
    }

    public static void sayHello() {
        System.out.println("Hola, soy la aplicación principal");
    }
}
