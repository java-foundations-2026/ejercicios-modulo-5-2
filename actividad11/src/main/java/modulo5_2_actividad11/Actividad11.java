package modulo5_2_actividad11;
import java.util.Scanner;
public class Actividad11 {
  public static void main(String[] args) {
//    int age = 35;
    // TODO: calcula la tarifa.
	  System.out.println("¿Cuantos años tienes?");
	  Scanner sc = new Scanner(System.in);
	  int age = sc.nextInt();
	  double tarifa = 0;
	    if(age < 5) {
	    	 tarifa = 0;
	    }else if(age < 18) {
	    	 tarifa = 3;
	    }else if(age < 65) {
	    	 tarifa = 5;
	    }else {
	    	 tarifa = 2;
	    }
	    System.out.println("Tarifa de "+ tarifa + " €");
  }
}
