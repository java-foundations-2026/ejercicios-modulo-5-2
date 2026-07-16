package modulo5_2_actividad15;

public class Actividad15 {
  public static void main(String[] args) {
    String tvType = "color";
    int size = 14;
    // TODO: calcula el descuento.
    if (tvType.equals("color") && size >= 14) {
    	System.out.println("Descuento: 8");
    }else {
    	System.out.println("Sin descuento");
    }
  }
}
