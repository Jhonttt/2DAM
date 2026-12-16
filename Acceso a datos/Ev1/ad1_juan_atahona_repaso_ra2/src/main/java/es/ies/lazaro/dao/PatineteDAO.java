package es.ies.lazaro.dao;

import java.sql.SQLException;
import java.util.List;

import es.ies.lazaro.model.Patinete;

public interface PatineteDAO {
  void createPatinete() throws SQLException;
  void insertPatinete(List<Patinete> patinetes) throws SQLException;
  List<Patinete> selectPatinetes() throws SQLException; 
}
