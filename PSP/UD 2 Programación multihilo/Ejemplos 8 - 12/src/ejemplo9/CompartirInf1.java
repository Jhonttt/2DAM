/**
 * @author Mabel
 */
public class CompartirInf1 {

	public static void main(String[] args) {
		Contador cont = new Contador(100);// se define objeto clase contador
		HiloA a = new HiloA("HiloA", cont);
		HiloB b = new HiloB("HiloB", cont);
		a.start();
		b.start();
	}

}
// A simple vista creeremos que debería ser el contador hiloA 400 (empieza en
// 100 y le suma 300) y en B 100, ya que resta 300
// Al probarlo sin sleep parece que la salida es la esperada, pero no siempre
// mostrará esto.