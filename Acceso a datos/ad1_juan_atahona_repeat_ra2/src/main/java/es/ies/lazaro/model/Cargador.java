package es.ies.lazaro.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.EqualsAndHashCode.Exclude;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
@NoArgsConstructor
public class Cargador {
  public enum Estado {
    OPERATIVO, AVERIADO
  }

  @Exclude
  private int id;
  @NonNull
  private String codigo;
  @NonNull
  private int potencia;
  @NonNull
  private Estado estado;
}
