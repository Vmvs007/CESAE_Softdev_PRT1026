package Ex10;

public class ContaBancaria {

    private String iban;
    private String titular;
    private double saldo = 0;

    public ContaBancaria(String iban, String titular) {
        this.iban = iban;
        this.titular = titular;
    }

    public String getIban() {
        return iban;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        System.out.println("Foram depositados " + valor + " € na conta do/a: " + this.titular);
        this.saldo += valor;
    }

    public void levantar(double valor) {

        if (this.saldo >= valor) {
            System.out.println("Foram levantados " + valor + " € da conta do/a: " + this.titular);
            this.saldo -= valor;
        } else {
            System.out.println("Saldo insuficiente para levantar " + valor + " € da conta do/a: " + this.titular);
        }


    }

    public void transferencia(ContaBancaria contaDestino, double valor) {

        if (this.saldo >= valor) {
            System.out.println("Foram transferidos " + valor + " € da conta do/a: " + this.titular + " para " + contaDestino.titular);
            this.saldo -= valor;
            contaDestino.saldo += valor;
        } else {
            System.out.println("Saldo insuficiente para transferir " + valor + " € da conta do/a: " + this.titular + " para " + contaDestino.titular);
        }


    }

    public void exibirDetalhes() {
        System.out.println(this.iban + " | " + this.titular + " | Saldo: " + this.saldo + " €");
    }

}
