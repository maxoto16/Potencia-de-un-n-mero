public class Main {
    public static int elevarPotencia(int base, int exponente) {
        if (exponente == 0) {
            return 1;
        } else {
            return base * elevarPotencia(base, exponente - 1);
        }
    }

    public static void main(String[] args) {
        int base = 2;
        int exponente = 3;
        int resultado = elevarPotencia(base, exponente);
        System.out.println(base + "^" + exponente + " = " + resultado);
    }
}