package modulo5_2_actividad11;

public class Actividad11 {
  public static void main(String[] args) {
    int age = 35;
    // TODO: calcula la tarifa.
    if (age > 17 && age < 65) {
    	System.out.println("Tarifa: 5");
    }else if (age > 64) {
    	System.out.println("Tarifa: 3");
    }else {
    	System.out.println("Tarifa: 3");
    }
  }
}
