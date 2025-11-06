


abstract class Figura {
    abstract void dibujar(); 
     void mostrarTipo() {  
        System.out.println("Soy una figura genérica");
    }
}

class Circulo extends Figura {
   @Override   //usar override para indicar que se esta sobrescribiendo un metodo
    void dibujar() {
        System.out.println("Dibujando un círculo");
    }
    @Override
    void mostrarTipo() {
        System.out.println("Soy un círculo");
    }
}

  public class prueba {
    public static void main(String[] args) {

       //Figura figura = new Figura();
       Figura f = new Circulo();
        f.dibujar();
        f.mostrarTipo(); 
    }
    }
