package modulo5_2_actividad14;

public class Actividad14 {
  public static void main(String[] args) {
    double income = 35000;
    double tax;
    // TODO: calcula el impuesto.
    if (income <= 20000) {
    	tax = 0;
    }else if(income <= 50000) {
    	tax = (income - 20000) * 0.10;
    }else {
    	tax =(30000*0.10) + ((income - 50000 )*0.20);
    }
    System.out.println("impuesto: " + tax );
  }
}
