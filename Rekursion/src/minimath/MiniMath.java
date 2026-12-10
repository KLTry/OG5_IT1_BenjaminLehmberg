package minimath;

public class MiniMath {

	public static int berechneFakultaet(int n){
		if( n == 0 ) 
			return 1;
		else
			return n * berechneFakultaet(n-1);
	}

	public static int berechneZweiHoch(int n){
		if (n == 0) {
			return 1;
		} else {
			return 2 * berechneZweiHoch(n - 1);
		}
	}

	public static int berechneSumme(int n){
		if(n==0){
	          return 0;
	      } else {
	        return n + berechneSumme(n - 1); 
	      }
	  }
	}

