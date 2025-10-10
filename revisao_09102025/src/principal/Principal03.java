package principal;

import model.Retangulo;

public class Principal03 {
    public static void main(String[] args) {
        /* Crie uma classe Retangulo com os atributos largura e altura.
        Implemente métodos para calcular a área e o perímetro do retângulo
        */

        Retangulo r1 = new Retangulo();
        r1.setAltura(50);
        r1.setLargura(40);

        double area = r1.calcularArea();
        System.out.printf("Área = %.2f %n", area);

        double perimetro = r1.calcularPerimetro();
        System.out.printf("Perímetro = %.2f", perimetro);


    }
}