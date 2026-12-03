package Ex03;

public class Main {
    public static void main(String[] args) {

        Retangulo r1 = new Retangulo("Azul",10,5);
        Retangulo terreno = new Retangulo("Verde",100,22);

        System.out.println(r1.calcularArea());
        System.out.println(r1.calcularPerimetro());

        System.out.println("===========================");

        System.out.println(terreno.calcularArea());
        System.out.println(terreno.calcularPerimetro());

    }
}
