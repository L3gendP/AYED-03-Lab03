package Ejercicio1;

import java.util.ArrayList;

public class BM1 {
	public static int BM(int[] v, int n) {				//O(1)
        int m = v[0];									//O(1)
        
        for (int i = 1; i < n; i++) {					//O(n)
            if (v[i] > m) {								//O(1)
                m = v[i];								//O(1)
            }
        }
		return m;										//O(1)
	}

}
// Por regla de la Suma O(n) + O(1) = O(n) complejidad del codigo
	
	
	
	
	
	


