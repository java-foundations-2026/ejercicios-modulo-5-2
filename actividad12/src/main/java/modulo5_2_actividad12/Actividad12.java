package modulo5_2_actividad12;

public class Actividad12 {
  public static void main(String[] args) {
    int grade = 82;
    // TODO: clasifica la nota.
    if(grade < 50) {
    	System.out.println("Insuficiente");
    	
    } else  if(grade >= 50 && grade < 70) {
    	System.out.println("Suficiente");
    	
    }else  if(grade >= 70 && grade < 92) {
    	System.out.println("Notable");
  }else {
	  System.out.println("Sobresaliente");
  }
  }
}
