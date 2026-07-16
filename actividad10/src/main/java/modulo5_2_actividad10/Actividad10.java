package modulo5_2_actividad10;

public class Actividad10 {
  public static void main(String[] args) {
    int numberOfGoals = 3;
    // TODO: usa el operador ternario.
    String str;
    str = (numberOfGoals == 1) ? " goal" : " goals";
    System.out.println("I scored " + numberOfGoals + str);
  }
}
