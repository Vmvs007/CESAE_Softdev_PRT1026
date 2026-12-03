package Ex03;

public class Retangulo {

    // 1. Variáveis de instância (atributos)
    private String cor;
    private int largura;
    private int altura;

    // 2. Construtor
    public Retangulo(String cor, int largura, int altura) {
        this.cor = cor;
        this.largura = largura;
        this.altura = altura;
    }

    // 3. Métodos de acesso (getters e setters)
    public String getCor() {
        return this.cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    // 4. Métodos "normais"

    public int calcularArea() {
        int area = this.largura * this.altura;
        return area;
    }

    public int calcularPerimetro() {
        int perimetro = this.largura + this.largura + this.altura + this.altura;
        return perimetro;
    }


}
