package modulo5_2_actividad12;

public class Actividad12 {
  public static void main(String[] args) {
    int grade = 82;
    // TODO: clasifica la nota.
    if(grade <= 15) {
    	System.out.println("Deficient");
    }else if(grade >= 15 && grade <= 50) {
    	System.out.println("Notable");
    }else if(grade >= 51 && grade <= 70) {
    	System.out.println("Notable");
   }else {
	   System.out.println("Good");
   }
  }
  
}

