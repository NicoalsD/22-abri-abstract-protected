public class EmpleadoTiempoCompleto extends Empleado {

    private double bonoFijo;

    public EmpleadoTiempoCompleto(String nombre, double salarioBase, String departamento, double bonoFijo) {
        super(nombre, salarioBase, departamento);
        this.bonoFijo = bonoFijo;
    }

    @Override
    public double calcularSalarioTotal() {
        return salarioBase + bonoFijo;
    }

    public double getBonoFijo() {
        return bonoFijo;
    }

    public void setBonoFijo(double bonoFijo) {
        this.bonoFijo = bonoFijo;
    }

    @Override
    public String toString() {
        return "EmpleadoTiempoCompleto{" +
                "nombre='" + getNombre() + '\'' +
                ", salarioBase=" + salarioBase +
                ", departamento='" + getDepartamento() + '\'' +
                ", bonoFijo=" + bonoFijo +
                ", salarioTotal=" + calcularSalarioTotal() +
                '}';
    }
}
