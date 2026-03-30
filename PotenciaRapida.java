public class PotenciaRapida {
    public static int potenciaRapida(int x, int y) {
        if (y == 0) { // O(1)
            return 1; // O(1)
        } else if (y % 2 == 0) { // O(1)
            int mitad = potenciaRapida(x, y / 2); // T(n/2)
            return mitad * mitad; // O(1)
        } else {
            return x * potenciaRapida(x, y - 1); // T(n-1)
        }
    }

    public static void main(String[] args) {
        int x = 2; // O(1)
        int y = 10; // O(1)
        int resultado = potenciaRapida(x, y); // O(log n)
        System.out.println("Resultado: " + resultado); // O(1)
    }
}