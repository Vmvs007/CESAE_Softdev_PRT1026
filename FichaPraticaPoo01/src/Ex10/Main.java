package Ex10;

public class Main {
    public static void main(String[] args) {

        ContaBancaria conta1 = new ContaBancaria("PT50 0022 2233","Joaquim");
        ContaBancaria conta2 = new ContaBancaria("PT50 0011 1111","Joana");
        ContaBancaria conta3 = new ContaBancaria("PT50 0099 9999","Juliana");

        conta1.exibirDetalhes();
        conta2.exibirDetalhes();
        conta3.exibirDetalhes();

        System.out.println("========================================================");

        conta1.depositar(500);
        conta2.depositar(25);

        conta1.exibirDetalhes();
        conta2.exibirDetalhes();
        conta3.exibirDetalhes();

        System.out.println("========================================================");

        conta1.levantar(100);
        conta2.levantar(2500);

        conta1.exibirDetalhes();
        conta2.exibirDetalhes();
        conta3.exibirDetalhes();

        System.out.println("========================================================");

        conta1.transferencia(conta3,50);
        conta2.transferencia(conta1,3.5);

        conta1.exibirDetalhes();
        conta2.exibirDetalhes();
        conta3.exibirDetalhes();
    }
}
