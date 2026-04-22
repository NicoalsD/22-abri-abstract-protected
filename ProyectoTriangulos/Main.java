public class Main {

    public static void main(String[] args) {
        Escaleno trianguloEscaleno = new Escaleno(4, 5, 6);
        Acutangulo trianguloAcutangulo = new Acutangulo(5, 6, 7);

        double perimetroEscaleno = trianguloEscaleno.Perimetro();
        double areaEscaleno = trianguloEscaleno.CalcularAreaconHipotenusa(3, 5);

        double perimetroAcutangulo = trianguloAcutangulo.Perimetro();
        double areaAcutangulo = trianguloAcutangulo.CalcularAreaconHipotenusa(8, 10);

        System.out.println("Triangulo Escaleno");
        System.out.println("Perimetro: " + perimetroEscaleno);
        System.out.println("Area con hipotenusa: " + areaEscaleno);

        System.out.println();

        System.out.println("Triangulo Acutangulo");
        System.out.println("Perimetro: " + perimetroAcutangulo);
        System.out.println("Area con hipotenusa: " + areaAcutangulo);
    }
}
