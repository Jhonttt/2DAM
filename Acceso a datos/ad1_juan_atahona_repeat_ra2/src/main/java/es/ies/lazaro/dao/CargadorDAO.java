package es.ies.lazaro.dao;

import java.sql.SQLException;
import java.util.List;

import es.ies.lazaro.model.Cargador;
import es.ies.lazaro.model.Cargador.Estado;

public interface CargadorDAO {
  void createCargadores() throws SQLException;
  void insertCargadores(List<Cargador> cargadores) throws SQLException;
  List<Cargador> selectCargadoresByEstado(Estado estado) throws SQLException;
  void registrarRevison(String codigo, int potencia) throws SQLException;
}