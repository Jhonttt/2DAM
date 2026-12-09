package es.ies.lazaro.model;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyVetoException;
import java.beans.VetoableChangeListener;

public class ValidadorPrecio implements VetoableChangeListener {

  @Override
  public void vetoableChange(PropertyChangeEvent evt) throws PropertyVetoException {
    double anterior = (Double) evt.getOldValue();
    double nuevo = (Double) evt.getNewValue();
    if (nuevo < 0) throw new PropertyVetoException("El precio no puede ser negativo: " + anterior, evt);
    if (anterior > 0 && nuevo > anterior * 1.5) throw new PropertyVetoException("Subida de más del 50%: de " + anterior + " a " + nuevo, evt);
  }
}
