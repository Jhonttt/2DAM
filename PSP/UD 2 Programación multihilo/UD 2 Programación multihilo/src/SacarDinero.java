/**
 *
 * @author Mabel
 */
class SacarDinero extends Thread {
	private final Cuenta c;
	private int amount;

	// constructor recibe una cadena para dar nombre al hilo y cuenta compartida por
	// varias personas.
	public SacarDinero(String n, Cuenta c, int amount) {
		super(n);
		this.c = c;
		this.amount = amount;

	}

	public void run() {
		c.retirarDinero(amount, getName()); // se saca siempre la cantidad de 10
	}
	// run
}