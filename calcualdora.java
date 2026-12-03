import java.util.Scanner;

public class calcualdora {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Primer numero: ");
        double numero1 = scanner.nextDouble();

        System.out.print("Operacion (+, -, *, /): ");
        char operacion = scanner.next().charAt(0);        System.out.print("Segundo numero: ");
        double numero2 = scanner.nextDouble();

        double resultado = 0;

        if (operacion == '+') {
            resultado = numero1 + numero2;
        } else if (operacion == '-') {
            resultado = numero1 - numero2;
        } else if (operacion == '*') {
            resultado = numero1 * numero2;
        } else if (operacion == '/') {
            resultado = numero1 / numero2;
        }

        System.out.println("Resultado: " + resultado);
        scanner.close();
    }
}
