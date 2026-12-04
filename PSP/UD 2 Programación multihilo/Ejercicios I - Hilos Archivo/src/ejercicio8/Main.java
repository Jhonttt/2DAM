package ejercicio8;

import java.util.ArrayList;
import java.util.List;

public class Main {
  private static final List<String> names = new ArrayList<>(List.of(
      "Papá pitufo",
      "Pitufina",
      "Filósofo",
      "Pintor",
      "Gruñón",
      "Bromista",
      "Dormilón",
      "Tímido",
      "Tontín",
      "Bonachón"));

  public static void main(String[] args) {
    for (String pitufo : names) {
      new Pitufo(pitufo).start();
    }
  }
}
