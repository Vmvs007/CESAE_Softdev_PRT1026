package Ex06;

public class Main {
    public static void main(String[] args) {

        Livro livro1 = new Livro("Ensaio sobre a cegueira","José Saramago","Romance",344,"1234-5678-1234");
        Livro livro2 = new Livro("As Aventuras de um Software Developer","Joaquim","Terror",1252,"1111-2222-3333");

        livro1.exibirDetalhes();
        livro2.exibirDetalhes();
    }
}
