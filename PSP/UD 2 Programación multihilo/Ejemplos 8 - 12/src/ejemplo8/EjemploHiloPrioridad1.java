

/**
 *
 * @author Mabel
 */
public class EjemploHiloPrioridad1 {
  public static void main(String args[]) {    
	  //Se definen 3 objetos y a cada uno se le asigna una prioridad. 
	  //El contador del hilo al que se le ha asignado mayor prioridad contará más deprisa. 
    HiloPrioridad1 h1 = new HiloPrioridad1("Hilo1");
    HiloPrioridad1 h2 = new HiloPrioridad1("Hilo2");
    HiloPrioridad1 h3 = new HiloPrioridad1("Hilo3");	

    
    System.out.println("Prioridad mínima: " + Thread.MIN_PRIORITY);
    System.out.println("Prioridad normal: " + Thread.NORM_PRIORITY);
    System.out.println("Prioridad máxima: " + Thread.MAX_PRIORITY);
    
    h1.setPriority(Thread.NORM_PRIORITY);
    h2.setPriority(Thread.MAX_PRIORITY);    
    h3.setPriority(Thread.MIN_PRIORITY);   
	
    h1.start();	
    h2.start();
    h3.start();  	

    try {
      Thread.sleep(100000);
    } catch (Exception e) { }


    h1.pararHilo();
    h2.pararHilo();
    h3.pararHilo();
	
    System.out.println("h2 (Prioridad Maxima): " + h2.getContador());
    System.out.println("h1 (Prioridad Normal): " + h1.getContador());  	
    System.out.println("h3 (Prioridad Minima): " + h3.getContador());

  }
  
}// No siempre ocurre que el máximo valor del contador lo obtiene el hilo con prioridad máxima.
//El comportamiento no está garantizado, depende de la plataforma en la que se ejecuten los programas.
//En la práctica no se suelen fijar a mano las prioridades de los hilos
