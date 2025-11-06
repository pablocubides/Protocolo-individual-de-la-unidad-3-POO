public abstract class Figura {
    protected String nombre;

    public Figura(String nombre) {
        this.nombre = nombre;
    }

    public abstract double calcularArea();

    public void mostrarArea() {
        System.out.println("El area de la figura " + nombre + " es: " + calcularArea());
    }

    public static class Circulo extends Figura {
        double radio;
        public Circulo(String nombre, double radio) {
            super(nombre);
            this.radio = radio;
        }

        @Override
        public double calcularArea() {
            return Math.PI * radio * radio;
        }
    }

    public static class Rectangulo extends Figura {
         double base;
         double altura;

        public Rectangulo(String nombre, double base, double altura) {
            super(nombre);
            this.base = base;
            this.altura = altura;
        }

        @Override
        public double calcularArea() {
            return base * altura;
        }
    }


    public static void main(String[] args) {
        Figura circulo = new Circulo("Circulo", 2.3);
        circulo.mostrarArea();

        Figura rectangulo = new Rectangulo("Rectangulo", 21, 8);
        rectangulo.mostrarArea();
    }
}
