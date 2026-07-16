package modulo5_2_actividad09;

import java.util.Scanner;

public class Actividad09 {
  public static void main(String[] args) {
//    double price = 12.0;
//    int rating = 5;
    // TODO: decide si interesa.
    Scanner sc = new Scanner(System.in);
    System.out.println("Escribe el precio que desees");
    double price = sc.nextDouble();
    System.out.println("Escribe la claseficacion que desees");
    int rating = sc.nextInt();
    if(price >= 12.0 && rating == 5) {
    	System.out.println("Me interesa ver la pelicula");
    }else {
    	System.out.println("No me interesa ver la pelicula");
    }
  }
}
