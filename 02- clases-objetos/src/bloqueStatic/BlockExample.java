package bloqueStatic;

public class BlockExample {
    static void main(String[] args) {
        System.out.println("Hola mundo...");
    }

    static {
        System.out.println("Bloque estático ejecutado..."); // Se ejecuta primero por ser un método estático
    }
}
