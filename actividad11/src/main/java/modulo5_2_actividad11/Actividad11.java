package modulo5_2_actividad11;

public class Actividad11 {
  public static void main(String[] args) {
    int age = 35;
    int fare;
    
    // TODO: calcula la tarifa.
    
    if (age < 18) {
        fare = 3;
    } else if (age <= 64) {
        fare = 5;
    } else {
        fare = 4;
    }

    System.out.println("Tarifa: " + fare);
    
  }
}
