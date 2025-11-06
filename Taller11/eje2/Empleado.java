public abstract class Empleado {
    protected String nombre;

    public Empleado(String nombre) {
        this.nombre = nombre;
    }

    public abstract double calcularSalario();

    public void mostrarSalario() {
        System.out.println("El salario del empleado " + nombre + " es " + calcularSalario());
    }

    public static class Gerente extends Empleado {
        private double salario;

        public Gerente(String nombre, double salario) {
            super(nombre);
            this.salario = salario;
        }

        @Override
        public double calcularSalario() {
            return salario;
        }
    }

    public static class Vendedor extends Empleado {
        private double salario;

        public Vendedor(String nombre, double salario) {
            super(nombre);
            this.salario = salario;
        }

        @Override
        public double calcularSalario() {
            return salario;
        }
    }

    public static void main(String[] args) {
        Empleado gerente = new Gerente("Felipe", 500000);
        gerente.mostrarSalario();

        Empleado vendedor = new Vendedor("Andres", 300000);
        vendedor.mostrarSalario();
    }
}