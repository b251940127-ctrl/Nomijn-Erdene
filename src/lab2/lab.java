15package lab2;
import java.util.Scanner;

public class lab {

	  public static void main(String[] args) {
	  
		  Scanner input = new Scanner(System.in);
		  
		    double  L, R, r, P=Math.PI;
		    
		    System.out.print("radiusaa oruul: "); 
		    r = input.nextInt();

		   
		    L=2*P*r;
		    R=3*L;

		    System.out.printf("toirgiin urt %f\n", L); 
		    System.out.printf("busluurin urt %f", R); 
		    
		    

		    input.close();  
	  }
	}
	




