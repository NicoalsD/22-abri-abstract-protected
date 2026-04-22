public abstract class TrianguloBase {

    public abstract double Perimetro();

    public double CalcularAreaconHipotenusa(int lado, int hipotenusa) {
        if (lado <= 0 || hipotenusa <= 0) {
            System.out.println("lado e hipotenusa deben ser mayores que 0");
        }

        if (hipotenusa <= lado) {
            System.out.println("la hipotenusa debe ser mayor que el lado");
        }

        double altura = Math.sqrt((hipotenusa * hipotenusa) - (lado * lado));
        return (lado * altura) / 2.0;
    }
}
