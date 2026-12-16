package es.ies.lazaro.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode.Exclude;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
public class Patinete {
  public enum Estado {
    DISPONIBLE, TALLER
  }

  @Exclude
  private int id;
  @NonNull
  private String matricula;
  @NonNull
  private int nivelBateria;
  @NonNull
  private Estado estado;
}
