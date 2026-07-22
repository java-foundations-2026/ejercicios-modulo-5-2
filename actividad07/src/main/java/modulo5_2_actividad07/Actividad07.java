package modulo5_2_actividad07;

public class Actividad07 {
  public static void main(String[] args) {
    int grade = 65;
    int numberDaysAbsent = 2;
    // TODO: comprueba los requisitos.
    
    if (grade >= 60 || numberDaysAbsent == 0) {
    	System.out.println("You qualify for a sports team");
    } else {
    	System.out.println("You don't qualify for a sports team");
    }
  }
}
