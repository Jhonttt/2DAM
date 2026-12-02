/**
 *
 * @author Mabel
 */
public class CompartirInf4 {
	public static void main(String[] args) {
		Cuenta c = new Cuenta(40);

		SacarDinero h1 = new SacarDinero("Ana", c, 30);
		SacarDinero h2 = new SacarDinero("Juan", c, 30);

		AgregarDinero h3 = new AgregarDinero("Luis", c, 100);
		AgregarDinero h4 = new AgregarDinero("Luis", c, 20);

		ConsultarDinero h5 = new ConsultarDinero("Periko", c);

		h1.start();
		h2.start();;
		h3.start();
		h4.start();
		h5.start();
	}
}