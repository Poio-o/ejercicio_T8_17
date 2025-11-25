public class App {
    public static void main(String[] args) throws Exception {
        long num = Long.parseLong(System.console().readLine("Introduzca un número binario: "));
        int numDecimal = 0;
        for (int i = 0; i < Mates.digitos(num); i++) {
            numDecimal += (Mates.digitoN(num, i) * Mates.potencia(2, Mates.digitos(num) - i - 1));
        }
        System.out.printf("%d en binario es %d en decimal.", num, numDecimal);
    }
}
