import java.util.List;

public class Triangulo extends FiguraGeometrica{
    private double altura;
    private double base;
    private List<Double> lados;

    public Triangulo(double altura, double base, double lado1, double lado2, double lado3){
        this.altura = altura;
        this.base = base;
        this.lados = List.of(lado1, lado2, lado3);
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }

    @Override
    public double calcularPerimetro() {
        return lados.stream().reduce(0.0, (soma, lado) -> soma + lado);
    }
    
}
