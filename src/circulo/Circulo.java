package circulo;

public class Circulo {
    public static double PI = 3.14165;
    public double radio;

    public Circulo ( double radioConstructor ){
        this.radio = radioConstructor;
    }

    public double calcularPerimetro(){
        double perimetro;
        perimetro = 2 * PI * radio;
        return perimetro;
    }
}
