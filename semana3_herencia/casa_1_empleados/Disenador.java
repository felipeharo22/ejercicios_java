public class Disenador extends Empleado {
    public Disenador(String identificacion, String nombre, double salarioBase) {
        super(identificacion, nombre, salarioBase);
    }

    public double calcularBono() {
        return getSalarioBase() * 0.08;
    }

    public String mostrarInformacion() {
        return "Disenador: " + super.mostrarInformacion() + " - Bono $" + calcularBono();
    }
}
