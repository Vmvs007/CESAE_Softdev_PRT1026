package Ex04;

public class Main {
    public static void main(String[] args) {

        Circulo sol = new Circulo("Amarelo", 100);
        Circulo lua = new Circulo("Branca", 20);

        if (sol.getRaio() > lua.getRaio()) {
            System.out.println("O círculo maior é: " + sol.getCor());
            System.out.println("Perímetro: " + sol.calcularPerimetro());
            System.out.println("Área: " + sol.calcularArea());
        } else {
            System.out.println("O círculo maior é: " + lua.getCor());
            System.out.println("Perímetro: " + lua.calcularPerimetro());
            System.out.println("Área: " + lua.calcularArea());
        }
    }
}
