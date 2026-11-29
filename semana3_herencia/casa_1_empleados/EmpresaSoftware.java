import java.util.ArrayList;

public class EmpresaSoftware {
    private ArrayList<Empleado> empleados;

    public EmpresaSoftware() {
        empleados = new ArrayList<>();
    }

    public void agregarEmpleado(Empleado empleado) {
        empleados.add(empleado);
    }

    public double calcularTotalBonos() {
        double total = 0;
        for (Empleado e : empleados) {
            total += e.calcularBono();
        }
        return total;
    }

    public String mostrarEmpleados() {
        String resultado = "";
        for (Empleado e : empleados) {
            resultado += e.mostrarInformacion() + "\n";
        }
        return resultado;
    }
}
