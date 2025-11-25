public abstract class FiguraGeometrica {
    public abstract double calcularArea();
    public abstract double calcularPerimetro();

    @Override
    public String toString() {
    return "\nArea: " + String.format("%.2f", calcularArea()) +
           "\nPerimetro: " + String.format("%.2f", calcularPerimetro());
    }
}
