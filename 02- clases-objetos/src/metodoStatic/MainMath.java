package metodoStatic;

public class MainMath {
    public static void main(String[] args) {
        int result = MathExample.add(2, 2);
        System.out.println("La suma es: " + result);

        MathExample mathExample = new MathExample();

        result = mathExample.substract(10, 4);
        System.out.println("La resta es: " + result);

        result = MathExample.substract(20, 4);
        System.out.println("La resta es: " + result);
    }
}
