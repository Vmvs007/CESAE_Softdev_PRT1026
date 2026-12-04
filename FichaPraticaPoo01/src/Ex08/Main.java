package Ex08;

public class Main {
    public static void main(String[] args) {

        Produto produto1 = new Produto("Torradeira", 50);
        Produto produto2 = new Produto("Máquina Lava Loiça", 200);
        Produto produto3 = new Produto("Batedeira", 23.5);

        produto1.exibirDetalhes();
        produto2.exibirDetalhes();
        produto3.exibirDetalhes();

        System.out.println("======================================");

        produto1.adquirir(15);
        produto2.adquirir(3);

        produto1.exibirDetalhes();
        produto2.exibirDetalhes();
        produto3.exibirDetalhes();

        System.out.println("======================================");

        produto1.vender(50);
        produto2.vender(1);

        produto1.exibirDetalhes();
        produto2.exibirDetalhes();
        produto3.exibirDetalhes();

        System.out.println("======================================");
    }
}
