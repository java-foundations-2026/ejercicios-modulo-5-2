package modulo5_2_actividad05;

public class Actividad05 {
  public static void main(String[] args) {
    int x = 0;
    int y = 10;
    boolean result = x != 0 && (y / x) > 2;
    System.out.println("Condición segura: " + result);
    if (result) {
        System.out.println("You qualify for the scholarship");
      } else {
        System.out.println("You do not qualify for the scholarship");
      }
  }
}
