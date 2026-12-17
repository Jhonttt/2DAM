package es.ies.lazaro.dao.impl;

import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLWarning;

import es.ies.lazaro.dao.CargadorDAO;
import es.ies.lazaro.db.ConnectionDB;
import es.ies.lazaro.model.Cargador;
import es.ies.lazaro.model.Cargador.Estado;
import es.ies.lazaro.utils.Colors;

public class CargadorDAOImpl implements CargadorDAO {
  private Cargador mapper(ResultSet rs) throws SQLException {
    return new Cargador(
        rs.getInt(1),
        rs.getString(2),
        rs.getInt(3),
        Estado.valueOf(rs.getString(4)));
  }

  private List<Cargador> read(PreparedStatement ps, Estado estado) throws SQLException {
    List<Cargador> cargadores = new ArrayList<>();
    try (ResultSet rs = ps.executeQuery()) {
      while (rs.next()) {
        cargadores.add(mapper(rs));
      }
    }
    return cargadores;
  }

  @Override
  public void createCargadores() throws SQLException {
    final String ddl = """
         CREATE TABLE IF NOT EXISTS cargadores (
          id INT PRIMARY KEY AUTO_INCREMENT,
          codigo VARCHAR(100) UNIQUE,
          potencia_kw INT,
          estado ENUM('OPERATIVO', 'AVERIADO')
        );
        """;
    try (Connection cn = ConnectionDB.getConnection();
        Statement st = cn.createStatement()) {
      st.execute(ddl);
      final SQLWarning alerta = st.getWarnings();
      if (alerta != null && alerta.getErrorCode() == 1050) {
        System.out.println(Colors.YELLOW + "La tabla 'cargadores' ya existe");
      } else {
        System.out.println(Colors.GREEN + "Tabla 'cargadores' creada");
      }
    }
  }

  @Override
  public void insertCargadores(final List<Cargador> cargadores) throws SQLException {
    final String insert = "INSERT INTO cargadores (codigo, potencia_kw, estado) VALUES (?, ?, ?)";
    try (Connection cn = ConnectionDB.getConnection()) {
      cn.setAutoCommit(false);
      try (PreparedStatement ps = cn.prepareStatement(insert)) {

        for (final Cargador c : cargadores) {
          ps.setString(1, c.getCodigo());
          ps.setInt(2, c.getPotencia());
          ps.setString(3, c.getEstado().toString());
          ps.addBatch();
        }

        ps.executeBatch();
        cn.commit();

        System.out.println(Colors.GREEN + "Se ha insertado el lote");
      } catch (final SQLException e) {
        try {
          cn.rollback();
        } catch (final SQLException rollbackE) {
          e.addSuppressed(rollbackE);
        }
        System.err.println(Colors.RED + "Error al ejecutar el lote: " + e.getMessage());
      }
    }
  }

  @Override
  public List<Cargador> selectCargadoresByEstado(Estado estado) throws SQLException {
    String select = "SELECT * from cargadores WHERE estado = ?";
    try (Connection cn = ConnectionDB.getConnection();
        PreparedStatement ps = cn.prepareStatement(select)) {
      ps.setString(1, estado.name());
      return read(ps, estado);
    }
  }

  @Override
  public void registrarRevison(String codigo, int potencia) throws SQLException {
    String call = "{CALL sp_registrar_revision(?, ?)}";
    try (Connection cn = ConnectionDB.getConnection();
        CallableStatement cs = cn.prepareCall(call)) {
      cs.setString(1, codigo);
      cs.setInt(2, potencia);
      boolean cambio = cs.executeUpdate() > 0;
      if (!cambio) {
        System.out.println(Colors.RED + "\nNo existe un cargador con el código: " + Colors.CYAN + codigo);
      }
    }

  }

}
