
/**
 *
 * @author Mabel
 */
//Método mail para usar la clase ObjetoCompartido que será compartido por los dos hilos del tipo HiloCadena1
//Los hilos usarán el método del objeto compartido para pintar la cadena.
//Aunque se sincronice el trozo de código la salida no es la esperada ya que la sincronización no garantiza el orden de las llamadas
//Nos interesa que las llamadas al método PintaCadena() se realicen de forma alternativa. --> wait(), notify(), notifyAll().
public class BloqueoHilos1 {
	public static void main(String[] args) {
		ObjetoCompartido com = new ObjetoCompartido();
		HiloCadena1  a = new HiloCadena1 (com, " A ");
		HiloCadena1  b = new HiloCadena1 (com, " B ");
		a.start();
		b.start();
	}
}//BloqueoHilosInicial