public interface Mates {

    // ---------- CAPICUA ----------
    public static boolean esCapicua(int num) {
        return esCapicua((long) num);
    }

    public static boolean esCapicua(long num) {
        return num == voltea(num);
    }

    // ---------- VOLTEAR ----------
    public static int voltea(int num) {
        return (int) voltea((long) num);
    }

    public static long voltea(long num) {
        long volteado = 0;
        while (num != 0) {
            long digito = num % 10;
            volteado = volteado * 10 + digito;
            num /= 10;
        }
        return volteado;
    }

    // ---------- DIGITOS ----------
    public static int digitos(int num) {
        return digitos((long) num);
    }

    public static int digitos(long num) {
        int contador = 0;
        do {
            contador++;
            num /= 10;
        } while (num != 0);
        return contador;
    }

    // ---------- PRIMOS ----------
    public static boolean esPrimo(int num) {
        return esPrimo((long) num);
    }

    public static boolean esPrimo(long num) {
        if (num <= 1) return false;
        for (long i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    public static int siguientePrimo(int num) {
        return (int) siguientePrimo((long) num);
    }

    public static long siguientePrimo(long num) {
        long siguiente = num + 1;
        while (!esPrimo(siguiente)) siguiente++;
        return siguiente;
    }

    // ---------- POTENCIA ----------
    public static double potencia(int base, int exp) {
        return potencia((long) base, exp);
    }

    public static double potencia(long base, int exp) {
        double total = 1;
        for (int i = 0; i < Math.abs(exp); i++) {
            if (exp > 0) total *= base;
            else total /= base;
        }
        return total;
    }

    // ---------- DIGITO N ----------
    public static int digitoN(int num, int posicion) {
        return digitoN((long) num, posicion);
    }

    public static int digitoN(long num, int posicion) {
        long inverso = voltea(num);
        int digito = 0;
        for (int i = 0; i <= posicion; i++) {
            digito = (int) (inverso % 10);
            inverso /= 10;
        }
        return digito;
    }

    // ---------- POSICION DIGITO ----------
    public static int posicionDeDigito(int num, int buscar) {
        return posicionDeDigito((long) num, buscar);
    }

    public static int posicionDeDigito(long num, int buscar) {
        num = voltea(num);
        int pos = 0;
        while (num != 0) {
            int digito = (int) (num % 10);
            if (digito == buscar) return pos;
            pos++;
            num /= 10;
        }
        return -1;
    }

    // ---------- QUITAR DIGITOS ----------
    public static int quitaPorDetras(int num, int quitar) {
        return (int) quitaPorDetras((long) num, quitar);
    }

    public static long quitaPorDetras(long num, int quitar) {
        return num / (long) potencia(10, quitar);
    }

    public static int quitaPorDelante(int num, int quitar) {
        return (int) quitaPorDelante((long) num, quitar);
    }

    public static long quitaPorDelante(long num, int quitar) {
        return num % (long) potencia(10, digitos(num) - quitar);
    }

    // ---------- PEGAR DIGITOS ----------
    public static int pegaPorDetras(int num, int pegar) {
        return (int) pegaPorDetras((long) num, (long) pegar);
    }

    public static long pegaPorDetras(long num, long pegar) {
        return num * (long) potencia(10, digitos(pegar)) + pegar;
    }

    public static int pegaPorDelante(int num, int pegar) {
        return (int) pegaPorDelante((long) num, (long) pegar);
    }

    public static long pegaPorDelante(long num, long pegar) {
        return pegar * (long) potencia(10, digitos(num)) + num;
    }

    // ---------- TROZO ----------
    public static int trozoDeNumero(int num, int inicio, int fin) {
        return (int) trozoDeNumero((long) num, inicio, fin);
    }

    public static long trozoDeNumero(long num, int inicio, int fin) {
        long resultado = quitaPorDetras(num, digitos(num) - fin - 1);
        resultado = quitaPorDelante(resultado, inicio);
        return resultado;
    }

    // ---------- JUNTAR ----------
    public static int juntaNumeros(int num1, int num2) {
        return (int) juntaNumeros((long) num1, (long) num2);
    }

    public static long juntaNumeros(long num1, long num2) {
        return pegaPorDetras(num1, num2);
    }
}

