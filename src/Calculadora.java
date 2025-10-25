public class Calculadora {

    /**
     * 1: Realiza la adición de dos números.
     * @param a Primer número.
     * @param b Segundo número.
     * @return La suma de a y b.
     */
    public static double sumar(double a, double b) {
        return a + b;
    }

    /**
     * 2: Calcula la diferencia entre dos números.
     * @param a Minuendo (Primer número).
     * @param b Sustraendo (Segundo número).
     * @return La resta de a y b.
     */
    public static double restar(double a, double b) {
        return a - b;
    }

    /**
     * 3: Calcula el producto de dos números.
     * @param a Primer factor.
     * @param b Segundo factor.
     * @return El producto de a y b.
     */
    public static double multiplicar(double a, double b) {
        return a * b;
    }

    /**
     * 4 y 5: Calcula el cociente de dos números.
     * @param a Dividendo.
     * @param b Divisor.
     * @return El cociente de a y b.
     * @throws ArithmeticException Si el divisor (b) es cero.
     */
    public static double dividir(double a, double b) {
        if (b == 0) {
            // Cumple con HU5: mensaje de error claro para división por cero
            throw new ArithmeticException("ERROR: No se puede dividir entre cero (5).");
        }
        return a / b;
    }
}
