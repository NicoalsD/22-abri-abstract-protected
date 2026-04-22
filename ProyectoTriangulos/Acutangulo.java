public class Acutangulo extends TrianguloBase {

    private final double lado1;
    private final double lado2;
    private final double lado3;

    public Acutangulo(double lado1, double lado2, double lado3) {
        if (lado1 <= 0 || lado2 <= 0 || lado3 <= 0) {
            System.out.println("Todos los lados deben ser mayores que 0");
        }

        if (lado1 + lado2 <= lado3 || lado1 + lado3 <= lado2 || lado2 + lado3 <= lado1) {
            System.out.println("Los lados no forman un triangulo valido");
        }

        double mayor = Math.max(lado1, Math.max(lado2, lado3));
        double sumaCuadradosMenores;

        if (mayor == lado1) {
            sumaCuadradosMenores = (lado2 * lado2) + (lado3 * lado3);
        } else if (mayor == lado2) {
            sumaCuadradosMenores = (lado1 * lado1) + (lado3 * lado3);
        } else {
            sumaCuadradosMenores = (lado1 * lado1) + (lado2 * lado2);
        }

        if ((mayor * mayor) >= sumaCuadradosMenores) {
            System.out.println("El triangulo no es acutangulo");
        }

        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    @Override
    public double Perimetro() {
        return lado1 + lado2 + lado3;
    }
}
