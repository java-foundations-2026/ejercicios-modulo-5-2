package modulo5_2_actividad14;

public class Actividad14 {
  public static void main(String[] args) {
    double income = 15000;
    // TODO: calcula el impuesto.
    if (income <= 20000) {
    	System.out.println("Impuesto: " + (income * 0.03));
    }
    else if (income >= 20000 && income < 40000) {
    	System.out.println("Impuesto: " + (income * 0.05));
    }else {
    	System.out.println("Impuesto: " + (income * 0.10));
    }
  }
}
