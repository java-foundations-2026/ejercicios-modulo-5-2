package modulo5_2_actividad12;

import java.util.Scanner;

public class Actividad12 {
  public static void main(String[] args) {
//    int grade = 82;
    // TODO: clasifica la nota.
	  System.out.println("Cuanto has sacado en el examen");
	  Scanner sc = new Scanner(System.in);
	  double grade = sc.nextDouble();
	  if(grade <= 59) {
		  System.out.println("Failing");
	  }else if(grade <= 74){
		   System.out.println("Passing");
	  }else if (grade <= 89) {
		  System.out.println("Good");
	  }else {
		  System.out.println("Excellent");
	  }
  }
}
