public abstract class Empleado {

    private String nombre;
    protected double salarioBase;
    private String departamento;

    public Empleado(String nombre, double salarioBase, String departamento) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
        this.departamento = departamento;
    }

    public abstract double calcularSalarioTotal();

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    @Override
    public String toString() {
        return "Empleado{" +
                "nombre='" + nombre + '\'' +
                ", salarioBase=" + salarioBase +
                ", departamento='" + departamento + '\'' +
                '}';
    }
}
