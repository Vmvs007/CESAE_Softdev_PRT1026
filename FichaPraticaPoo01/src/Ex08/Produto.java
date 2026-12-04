package Ex08;

public class Produto {
    private String nome;
    private double preco;
    private int stock = 0;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getStock() {
        return stock;
    }

    public void adquirir(int quantidade) {
        System.out.println("Foram adquiridas " + quantidade + " unidades do produto: " + this.nome);
        this.stock += quantidade;
    }

    public void vender(int quantidade) {
        if (this.stock >= quantidade) {
            System.out.println("Foram vendidas " + quantidade + " unidades do produto: " + this.nome);
            this.stock -= quantidade;
        } else {
            System.out.println("Venda não efetuada, não temos stock para vender " + quantidade + " unidades do produto: " + this.nome);
        }

    }

    public void exibirDetalhes() {
        System.out.println(this.nome + " | " + this.preco + " € | Stock: " + this.stock);
    }
}
