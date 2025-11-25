public class Main {
    public static void main(String[] args) {

        // Triângulo
        Triangulo t1 = new Triangulo(3, 4, 3, 4, 5);
        System.out.println("Triangulo" + t1 + "\n");

        Triangulo t2 = new Triangulo(3, 4, 5, 5, 5);
        System.out.println("Triangulo" + t2 + "\n");

        Triangulo t3 = new Triangulo(3, 4, 6, 6, 5);
        System.out.println("Triangulo" + t3 + "\n");

        // Quadrado
        Quadrado q = new Quadrado(5);
        System.out.println("Quadrado" + q + "\n");

        // Círculo 
        Circulo c = new Circulo(3);
        System.out.println("Circulo" + c + "\n");
    }

}
