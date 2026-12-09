
public class FibonacciAlgorithmus {

	public int e(int n) {
		if(n < 0){
			return 0;
		} 
		if(n < 2){
			return n;
		}else {

			return e(n - 1) + e(n - 2);
		}
	}
	
	public static void main(String[] args) {
		
		
	}
}

