package modulo5_2_actividad14;

public class Actividad14 {
  public static void main(String[] args) {
    double income = 35000;
    
    // TODO: calcula el impuesto.
    
    if(income <= 30000) {
    	System.out.println("Impuesto: 1000.0");
    }else if(income >= 30000) {
    	System.out.println("Impuesto: 1500.0");
    }else {
    	System.out.println("Impuesto: 2000.0");
    }
    
  }
}
