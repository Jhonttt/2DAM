//Se define una variable contador que se incrementa en el método run()
//Se define un método para obtener el valor de la variable
//Se define otro método para finalizar el hilo.

/**
 *
 * @author Mabel
 */
class HiloPrioridad1 extends Thread {
  private int c = 0;
  private boolean stopHilo= false; 
  
  public HiloPrioridad1(String nombre) {
    super(nombre);		
  }
  public int getContador()  {
    return c;
  }  
  public void pararHilo()  {
    stopHilo = true;         
  }  
  public void run() {
    while (!stopHilo) {
    	try {Thread.sleep(2);} catch (Exception e) { }
    	c++;      	
    } 
    System.out.println("Fin hilo: "+this.getName());
  }//
}