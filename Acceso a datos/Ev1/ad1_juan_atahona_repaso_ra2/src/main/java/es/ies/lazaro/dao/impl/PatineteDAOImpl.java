package es.ies.lazaro.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLWarning;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import es.ies.lazaro.dao.PatineteDAO;
import es.ies.lazaro.db.ConnectionDB;
import es.ies.lazaro.model.Patinete;
import es.ies.lazaro.model.Patinete.Estado;
import es.ies.lazaro.utils.Colors;

public class PatineteDAOImpl implements PatineteDAO {

  private static Patinete mapper(ResultSet rs) throws SQLException {
    return new Patinete(
        rs.getInt(1),
        rs.getString(2),
        rs.getInt(3),
        Estado.valueOf(rs.getString(4)));
  }

  @Override
  public void createPatinete() throws SQLException {
    String CREATE = """
        CREATE TABLE IF NOT EXISTS patinetes (
            id INT PRIMARY KEY AUTO_INCREMENT,
            matricula VARCHAR(100) UNIQUE,
            nivelBateria INT,
            estado ENUM('DISPONIBLE', 'TALLER')
        )
        """;
    try (Connection cn = ConnectionDB.getConnection();
        Statement st = cn.createStatement()) {
      st.executeUpdate(CREATE);
      SQLWarning aviso = st.getWarnings();
      if (aviso != null && aviso.getErrorCode() == 1050) {
        System.out.println(Colors.YELLOW + "La tabla patinetes ya existe" + Colors.RESET);
      } else {
        System.out.println(Colors.GREEN + "Tabla patinetes creada" + Colors.RESET);
      }
    }
  }

  @Override
  public void insertPatinete(List<Patinete> patinetes) throws SQLException {
    String INSERT = "INSERT INTO patinetes (matricula, nivelBateria, estado) VALUES (?, ?, ?)";

    try (Connection cn = ConnectionDB.getConnection()) {
      cn.setAutoCommit(false);
      try (PreparedStatement ps = cn.prepareStatement(INSERT)) {
        for (Patinete p : patinetes) {
          ps.setString(1, p.getMatricula());
          ps.setInt(2, p.getNivelBateria());
          ps.setString(3, p.getEstado().name());
          ps.executeUpdate();
        }
        cn.commit();
        System.out.println(Colors.GREEN + "Patinetes insertados correctamente");
      } catch (SQLException e) {
        cn.rollback();
        throw e;
      }
    }
  }

  @Override
  public List<Patinete> selectPatinetes() throws SQLException {
    String SELECT = "SELECT id, matricula, nivelBateria, estado FROM patinetes WHERE estado = 'TALLER'";
    List<Patinete> patinetes = new ArrayList<>();
    try (Connection cn = ConnectionDB.getConnection();
        Statement st = cn.createStatement();
        ResultSet rs = st.executeQuery(SELECT)) {

      while (rs.next()) {
        patinetes.add(mapper(rs));
      }
    }
    return patinetes;
  }

}
