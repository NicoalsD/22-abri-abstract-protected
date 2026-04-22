public class Main {

    public static void main(String[] args) {

        // Empleado empleado1 = new Empleado("Jeni", 1000, "Nariño");

        Empleado empleadoTiempoCompleto =
                new EmpleadoTiempoCompleto("Ana Perez", 2500.0, "Sistemas", 450.0);

        Empleado empleadoPorHoras =
                new EmpleadoPorHoras("Luis Gomez", 1200.0, "Soporte", 40, 18.5);

        System.out.println(empleadoTiempoCompleto);
        System.out.println("Salario total tiempo completo: " + empleadoTiempoCompleto.calcularSalarioTotal());

        System.out.println();

        System.out.println(empleadoPorHoras);
        System.out.println("Salario total por horas: " + empleadoPorHoras.calcularSalarioTotal());
    }
}
