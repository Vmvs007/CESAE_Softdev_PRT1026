package Ex07;

public class Main {
    public static void main(String[] args) {

        Aluno aluno1= new Aluno("Joaquim",20,"quim@mail.pt","Software Developer",12);
        Aluno aluno2= new Aluno("Joana",41,"joana@mail.pt","Data Analyst",6);

        aluno1.exibirDetalhes();
        aluno2.exibirDetalhes();


        System.out.println("===================================================");
        aluno1.felizAniversario();

        aluno1.exibirDetalhes();
        aluno2.exibirDetalhes();

        System.out.println("===================================================");

        if(aluno1.situacaoAprovacao()){
            System.out.println(aluno1.getNome()+": Aprovado");
        }else{
            System.out.println(aluno1.getNome()+": Reprovado");
        }

    }
}
