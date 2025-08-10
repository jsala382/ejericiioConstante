import circulo.Circulo;

public class Main {
    public static void main(String[] args) {
        double resultado;
        Circulo circulo = new Circulo(5);
        resultado =   circulo.calcularPerimetro();
        System.out.printf("El perimetro de la circunferencia es: %.2f%n ", resultado);
    }
}