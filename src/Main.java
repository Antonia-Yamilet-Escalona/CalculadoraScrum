
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // T6: Creación del objeto Scanner para la entrada de datos
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Pruebas de la Calculadora Interactiva (Sprint Backlog) ---");

        // 1. Solicitud de valores al usuario
        System.out.print("Ingrese el primer número (Num1): ");
        // Intentamos leer un double; si falla, el programa terminará con error.
        double num1 = scanner.nextDouble();

        System.out.print("Ingrese el segundo número (Num2): ");
        double num2 = scanner.nextDouble();

        System.out.println("\nCalculando resultados con Num1 = " + num1 + " y Num2 = " + num2 + "...");

        // --- Ejecución de Pruebas (T1 a T4) ---

        // T1: Prueba de Suma (1)
        double resultadoSuma = Calculadora.sumar(num1, num2);
        System.out.println("1. Suma: " + num1 + " + " + num2 + " = " + resultadoSuma);

        // T2: Prueba de Resta (2)
        double resultadoResta = Calculadora.restar(num1, num2);
        System.out.println("2. Resta: " + num1 + " - " + num2 + " = " + resultadoResta);

        // T3: Prueba de Multiplicación (3)
        double resultadoMultiplicacion = Calculadora.multiplicar(num1, num2);
        System.out.println("3. Multiplicación: " + num1 + " * " + num2 + " = " + resultadoMultiplicacion);

        // T4: Prueba de División (4)
        if (num2 != 0) {
            double resultadoDivision = Calculadora.dividir(num1, num2);
            System.out.println("4. División: " + num1 + " / " + num2 + " = " + resultadoDivision);
        } else {
            System.out.println("4. División: El segundo número es cero. Saltando la prueba normal.");
        }

        // --- T5: Prueba de Validación de División por Cero (5) ---
        System.out.print("\n5. Prueba de División por Cero (Forzando b=0): ");
        try {
            Calculadora.dividir(num1, 0.0);
        } catch (ArithmeticException e) {
            // Se captura la excepción, validando el cumplimiento de 5.
            System.out.println("Captura Exitosa: " + e.getMessage());
        }

        // T6: Cierre del scanner para liberar recursos
        scanner.close();

        System.out.println("\n--- T7: Documentación y Funcionalidad completas. Meta del Sprint alcanzada. ---");
    }
}