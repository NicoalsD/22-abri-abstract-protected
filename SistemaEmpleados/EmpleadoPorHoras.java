public class EmpleadoPorHoras extends Empleado {

    private int horasTrabajadas;
    private double tarifaPorHora;

    public EmpleadoPorHoras(String nombre, double salarioBase, String departamento, int horasTrabajadas, double tarifaPorHora) {
        super(nombre, salarioBase, departamento);
        this.horasTrabajadas = horasTrabajadas;
        this.tarifaPorHora = tarifaPorHora;
    }

    @Override
    public double calcularSalarioTotal() {
        return salarioBase + (horasTrabajadas * tarifaPorHora);
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(int horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }

    public double getTarifaPorHora() {
        return tarifaPorHora;
    }

    public void setTarifaPorHora(double tarifaPorHora) {
        this.tarifaPorHora = tarifaPorHora;
    }

    @Override
    public String toString() {
        return "EmpleadoPorHoras{" +
                "nombre='" + getNombre() + '\'' +
                ", salarioBase=" + salarioBase +
                ", departamento='" + getDepartamento() + '\'' +
                ", horasTrabajadas=" + horasTrabajadas +
                ", tarifaPorHora=" + tarifaPorHora +
                ", salarioTotal=" + calcularSalarioTotal() +
                '}';
    }
}
