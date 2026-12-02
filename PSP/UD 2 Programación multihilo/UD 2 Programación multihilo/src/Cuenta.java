import utils.Colors;

/**
 *
 * @author Mabel
 */
class Cuenta {
	private int saldo;

	Cuenta(int s) {
		saldo = s;
	}

	public int getSaldo() {
		return saldo;
	}

	public void restar(int cantidad) {
		saldo -= cantidad;
	}

	public void sumar(int cantidad) {
		saldo += cantidad;
	}

	// public synchronized void RetirarDinero(int cant, String nom) {
	public synchronized void retirarDinero(int cant, String nom) {
		if (getSaldo() < cant) {
			System.out.println(Colors.BLUE + nom + ": SE VA A RETIRAR SALDO (ACTUAL ES: " + getSaldo() + ")");
			System.out.println(Colors.RED + "SALDO NEGATIVO => " + getSaldo());
			return;
		}

		System.out.println(Colors.BLUE + nom + ": SE VA A RETIRAR SALDO (ACTUAL ES: " + getSaldo() + ")");
		try {
			Thread.sleep(500);// para que el hilo se duerma mientras el otro hace operaciones.
		} catch (InterruptedException ex) {
		}

		restar(cant);

		System.out.println(Colors.GREEN + "\t" + nom + " retira =>" + cant + " ACTUAL(" + getSaldo() + ")");

	}

	// public synchronized void ingresarDinero(int cant, String nom) {
	public synchronized void ingresarDinero(int cant, String nom) {
		System.out.println(Colors.BLUE + nom + ": SE VA A INGRESAR SALDO (ACTUAL ES: " + getSaldo() + ")");
		try {
			Thread.sleep(500);// para que el hilo se duerma mientras el otro hace operaciones.
		} catch (InterruptedException ex) {
		}

		sumar(cant);

		System.out.println(Colors.GREEN + "\t" + nom + " ingresa =>" + cant + " ACTUAL(" + getSaldo() + ")");
	}

	// public synchronized void ingresarDinero(int cant, String nom) {
	public synchronized void consultarDinero(String nom) {
		if (getSaldo() < 0) {
			System.out.println(nom + ": SALDO NEGATIVO => " + getSaldo());
			return;
		}

		try {
			Thread.sleep(500);// para que el hilo se duerma mientras el otro hace operaciones.
		} catch (InterruptedException ex) {
		}

		System.out.println(Colors.BLUE + nom + ": SALDO ACTUAL => " + getSaldo());
	}
}