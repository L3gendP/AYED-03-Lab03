import java.util.HashMap;
import java.util.Map;

class FibonacciMemoizado {
    static Map<Integer, Long> memo = new HashMap<>();

    static long fibonacci(int n) {
        if (n <= 1)
            return n;
        if (memo.containsKey(n))
            return memo.get(n);

        long resultado = fibonacci(n - 1) + fibonacci(n - 2);
        memo.put(n, resultado);
        return resultado;
    }

    public static void main(String[] args) {
        int n = 6;
        System.out.println("Fibonacci de " + n + ": "
                + fibonacci(n));
    }
}

