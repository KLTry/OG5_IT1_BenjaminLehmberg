package fibonacci;

public class Fibonacci{
   Fibonacci(){
   }
   
  long fiboRekursiv(int n){
  		if(n < 0){
  			return 0;
  		} 
  		if(n < 2){
  			return n;
  		}else {

  			return e(n - 1) + e(n - 2);
  		}
  	}
 

  long fiboIterativ(int n){
     return 0;
  }
}

