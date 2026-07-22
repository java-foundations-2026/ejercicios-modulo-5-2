package modulo5_2_actividad08;

public class Actividad08 {
  public static void main(String[] args) {
    int grade = 70;
    int numberDaysAbsent = 1;
    boolean madeFreeTutor = grade >= 88;
    // TODO: decide si recibe tutoría.
    
    boolean freeTutoring;

    if (!madeFreeTutor && numberDaysAbsent <= 2) {
        freeTutoring = true;
    } else {
        freeTutoring = false;
    }

    System.out.println("Free Tutoring = " + freeTutoring);
    
  }
}
