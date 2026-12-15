package es.dam.ud3.clientes.modelo;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyVetoException;
import java.beans.VetoableChangeListener;

public class ValidadorEmail implements VetoableChangeListener {

  @Override
  public void vetoableChange(PropertyChangeEvent evento) throws PropertyVetoException {
    if (!"email".equals(evento.getPropertyName())) {
      return;
    }

    String email = (String) evento.getNewValue();
    if (email == null || !email.contains("@")
        || !email.substring(email.indexOf('@') + 1).contains(".")) {
      throw new PropertyVetoException("Correo inválido: " + email, evento);
    }
  }
}
