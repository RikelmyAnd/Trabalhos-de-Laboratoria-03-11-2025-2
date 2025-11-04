package formas.org.model;

public class Triangulo extends Figura {
    private double base;
    private double altura;
    private double lado1;
    private double lado2;
    private double lado3;

    public Triangulo(double base, double altura, double lado1, double lado2, double lado3) {
        this.base = base;
        this.altura = altura;
        this.lado1 = this.base;
        this.lado2 = this.base;
        this.lado3 = this.base;
    }

    @Override
    public double calcularArea(){
        return (base * altura) / 2;
    }

    @Override
    public double calcularPerimetro (){
        return lado1 + lado2 + lado3;
    }
}
