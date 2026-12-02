/**
 *
 * @author Mabel
 */
//En esta clase se usa el método del objeto contador que incrementa en uno su valor
class HiloA extends Thread {
    private Contador contador;
	
    public HiloA(String n, Contador c) {
        setName(n);
        contador = c;
    }
	
    public void run() {
        for (int j = 0; j < 300; j++) {
            contador.incrementa();
            //try { sleep(100);} catch (InterruptedException e) {		}
            //Se añade el sleep para probar que un hilo se duerma y mientras el otro haga otra operación con el contador
	}
	System.out.println(getName() + " contador vale " + contador.getValor());
    }
}// FIN HILOA