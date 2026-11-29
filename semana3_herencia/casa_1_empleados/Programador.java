public class Programador extends Empleado {
    public Programador(String identificacion, String nombre, double salarioBase) {
        super(identificacion, nombre, salarioBase);
    }

    public double calcularBono() {
        return getSalarioBase() * 0.15;
    }

    public String mostrarInformacion() {
        return "Programador: " + super.mostrarInformacion() + " - Bono $" + calcularBono();
    }
}
