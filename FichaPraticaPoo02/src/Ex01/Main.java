package Ex01;

public class Main {
    public static void main(String[] args) {

        Carro carroFiat = new Carro("Fiat", "500", "Rosa", 2016, 90, 1000, TipoCombustivel.GASOLINA, 8);
        Carro carroFerrari = new Carro("Ferrari", "SF90", "Vermelho", 2022, 800, 5000, TipoCombustivel.GASOLINA, 23);
        Carro carroPeugeot = new Carro("Peugeot", "108", "Cinza", 1965, 200, 900, TipoCombustivel.DIESEL, 15);
        Carro carroMataVelhos = new Carro("Mata", "Velhos", "Amarelo", 1970, 1200, 1500, TipoCombustivel.GASOLINA, 20);

        carroFiat.ligar();
        carroFerrari.ligar();
        carroPeugeot.ligar();
        carroMataVelhos.ligar();

        System.out.println("======================================================");

        System.out.println("VENCEDOR CORRIDA 1");
        Carro vencedor1 = carroFiat.corrida(carroFerrari);
        vencedor1.exibirDetalhes();

        System.out.println("\n======================================================");

        System.out.println("VENCEDOR CORRIDA 2");
        Carro vencedor2 = carroPeugeot.corrida(carroMataVelhos);
        vencedor2.exibirDetalhes();

        System.out.println("\n======================================================");

        System.out.println("VENCEDOR CORRIDA FINAL");
        Carro vencedorFinal = vencedor1.corrida(vencedor2);
        vencedorFinal.exibirDetalhes();
    }
}
