package modulo5_2_actividad15;

public class Actividad15 {
  public static void main(String[] args) {
    String tvType = "color";
    int size = 14;
    int descuento;
    // TODO: calcula el descuento.
    if (tvType == "color" && size == 8) {
    	descuento = 15;
    }
    else if (tvType == "color" && size == 12) {
    	descuento = 12;
    	
    }else {
    	descuento = 8;
    	
    }
    		System.out.println("Descuento: " + descuento);
  }
}
