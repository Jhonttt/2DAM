package es.ies.lazaro;

import java.sql.SQLException;
import java.util.List;

import es.ies.lazaro.dao.PatineteDAO;
import es.ies.lazaro.dao.impl.PatineteDAOImpl;
import es.ies.lazaro.model.Patinete;
import es.ies.lazaro.model.Patinete.Estado;
import es.ies.lazaro.utils.Colors;

public class GestionFlotaJDBC {
  public static void main(String[] args) {
    PatineteDAO dao = new PatineteDAOImpl();
    try {
      dao.createPatinete();
      dao.insertPatinete(List.of(
          new Patinete("PAT-001", 95, Estado.DISPONIBLE),
          new Patinete("PAT-002", 60, Estado.DISPONIBLE),
          new Patinete("PAT-003", 10, Estado.TALLER),
          new Patinete("PAT-004", 0, Estado.TALLER)));

         
      List<Patinete> patinetes = dao.selectPatinetes();

      patinetes.forEach(e -> System.out.println(Colors.BLUE + e));

    } catch (SQLException e) {
      System.err.println(Colors.RED + "Error en la base de datos: " + e.getMessage());
    }
  }
}
