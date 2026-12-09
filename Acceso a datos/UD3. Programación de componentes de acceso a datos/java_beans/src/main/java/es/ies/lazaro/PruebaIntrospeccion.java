package es.ies.lazaro;

import java.beans.BeanInfo;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;

import es.ies.lazaro.model.Producto;

public class PruebaIntrospeccion {
    public static void main(String[] args) throws IntrospectionException {
        BeanInfo info = Introspector.getBeanInfo(Producto.class, Object.class);
        for (PropertyDescriptor pd : info.getPropertyDescriptors()) {
            System.out.println(pd.getName() + "-> " + pd.getPropertyType().getSimpleName());
        }

        
    }
}