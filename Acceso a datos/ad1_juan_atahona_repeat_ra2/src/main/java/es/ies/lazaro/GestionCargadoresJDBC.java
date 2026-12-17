package es.ies.lazaro;

import java.sql.SQLException;
import java.util.List;

import es.ies.lazaro.dao.CargadorDAO;
import es.ies.lazaro.dao.impl.CargadorDAOImpl;
import es.ies.lazaro.model.Cargador;
import es.ies.lazaro.model.Cargador.Estado;
import es.ies.lazaro.utils.Colors;

public class GestionCargadoresJDBC {
  public static void main(String[] args) {
    try {
      // 🌍 Tal como pide el enunciado 👍
      // ❗ Instanciamos el dao
      CargadorDAO dao = new CargadorDAOImpl();
      // 😊 Creamos la tabla cargadores en caso de que no exista
      dao.createCargadores();
      // 😂 Insertamos los datos de ejemplo
      dao.insertCargadores(List.of(
        new Cargador("MAD-CH-001", 22, Estado.OPERATIVO),
        new Cargador("MAD-CH-002", 50, Estado.AVERIADO),
        new Cargador("MAD-CH-003", 150, Estado.AVERIADO),
        new Cargador("MAD-CH-004", 11, Estado.AVERIADO)
      ));

      // ❤️ Volvemos a insertar más datos de ejemplo que fallaran
      dao.insertCargadores(List.of(
        new Cargador("MAD-CH-005", 50, Estado.OPERATIVO),
        new Cargador("MAD-CH-002", 50, Estado.AVERIADO)
      ));

      // 😁 Imprimimos los cargadores averiados
      System.out.println(Colors.PURPLE);
      dao.selectCargadoresByEstado(Estado.AVERIADO).forEach(System.out::println);
      
      // 📕 Ejecutamos varias funciones
      dao.registrarRevison("MAD-CH-003", 120);
      // ❌ Provocamos un aviso ya que no existe el código MAD-CH-999
      dao.registrarRevison("MAD-CH-999", 75);
      
      // 🤦‍♂️ Imprimimos de nuevo una última vez
      System.out.println(Colors.BLUE);
      dao.selectCargadoresByEstado(Estado.AVERIADO).forEach(System.out::println);
    } catch (SQLException e) {
      // ╰(*°▽°*)╯ Y como olvidaros de gestionar las excepciones
      System.err.println(Colors.RED + "Error en la base de datos: " + e.getMessage());
      // 🫢 Y todo con colorines
      // (*/ω＼*) Desea algo más señor juanito?
    }
  }
}
