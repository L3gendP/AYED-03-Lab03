package Actividad2;

public class potencia (double x, int y){
	double t;								
	if (y == 0)								//O(1)
		return 1.0;							//O(1)
	if (y % 2 == 1)							//O(n)
		return x * potencia(x, y - 1);		//T(n)=T(n−1)+O(1) = O(n)
	else {
		t = potencia(x, y / 2);				//T(n)=T(n/2)+O(1) = O(log n)
		return t * t;						//O(n)					
	}
}
//Por regla de la suma O(n) + O(log n) = O(log n)