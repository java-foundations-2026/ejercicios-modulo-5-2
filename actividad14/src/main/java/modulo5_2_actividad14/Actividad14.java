package modulo5_2_actividad14;

public class Actividad14 {
  public static void main(String[] args) {
    double income = 35000;
    double tax;
    
    // TODO: calcula el impuesto.
    
    if (income <= 20000) {
        tax = 0;
    } else if (income <= 40000) {
        tax = 1500;
    } else {
        tax = 3000;
    }

    System.out.println("Impuesto: " + tax);
    
  }
}
