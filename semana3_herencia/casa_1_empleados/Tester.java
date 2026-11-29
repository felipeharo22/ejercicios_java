public class Tester extends Empleado {
    public Tester(String identificacion, String nombre, double salarioBase) {
        super(identificacion, nombre, salarioBase);
    }

    public double calcularBono() {
        return getSalarioBase() * 0.10;
    }

    public String mostrarInformacion() {
        return "Tester: " + super.mostrarInformacion() + " - Bono $" + calcularBono();
    }
}
