public class Main {
    public static void main(String[] args) {
        Empleado e1 = new Programador("E01", "Ana", 1500);
        Empleado e2 = new Tester("E02", "Luis", 1200);
        Empleado e3 = new Disenador("E03", "Marta", 1100);
        Empleado e4 = new Programador("E04", "Pedro", 1800);

        EmpresaSoftware empresa = new EmpresaSoftware();
        empresa.agregarEmpleado(e1);
        empresa.agregarEmpleado(e2);
        empresa.agregarEmpleado(e3);
        empresa.agregarEmpleado(e4);

        System.out.println(empresa.mostrarEmpleados());
        System.out.println("Bono programador: " + e1.calcularBono());
        System.out.println("Bono tester: " + e2.calcularBono());
        System.out.println("Bono disenador: " + e3.calcularBono());
        System.out.println("Total de bonos: " + empresa.calcularTotalBonos());
    }
}
