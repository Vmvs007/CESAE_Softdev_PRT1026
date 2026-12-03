package Ex02;

public class Main {
    public static void main(String[] args) {

        Edificio edificio1 = new Edificio("Edifício Universal", "Rua das Flores", "Porto", "Branca", 3, true);

        System.out.println(edificio1.getNome());
        System.out.println(edificio1.getRua());
        System.out.println(edificio1.getCidade());
        System.out.println(edificio1.getCorFachada());
        System.out.println("Andares: " + edificio1.getNumAndares());
        System.out.println("Tem garagem: " + edificio1.isTemGaragem());

        edificio1.setCorFachada("Amarela");

        System.out.println("===============================");

        System.out.println(edificio1.getNome());
        System.out.println(edificio1.getRua());
        System.out.println(edificio1.getCidade());
        System.out.println(edificio1.getCorFachada());
        System.out.println("Andares: " + edificio1.getNumAndares());
        System.out.println("Tem garagem: " + edificio1.isTemGaragem());
    }
}
