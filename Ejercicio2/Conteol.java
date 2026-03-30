package Ejercicio2;

public class Conteol {
	public static int ConteoI(int[] v, int n) {
        int conteo = 0;									//O(1)

        for (int i = 0; i <= n - 2; i++) {				//O(n)
            for (int j = i + 1; j <= n - 1; j++) {		//O(n^2) es cuadratica porque depende del for anterior
                if (v[i] == v[j]) {						//O(1)
                    conteo++;							//O(1)
                }
            }
        }
        return conteo;									//O(1)
	}
}

// Por regla de la suma O(n) + O(n^2) = O(n^2) complejidad del codigo