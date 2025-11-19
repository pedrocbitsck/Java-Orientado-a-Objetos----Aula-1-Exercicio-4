package Exercicio_4;
public class Main {
    public static void main(String[] args) {
           
        Retangulo r = new Retangulo();
        r.base = 5;
        r.altura = 3;
        System.out.println("Área do retângulo: " + r.calcularArea());
        System.out.println("Perímetro do retângulo: " + r.calcularPerimetro());

        System.out.println("---------------------");

    }   
}
