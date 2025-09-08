package Etapa2;

public class C08EX26 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        for (int x=1; x<=10; x++){
            for (int i = 1; i <= 10; i++) {
                for (int y = 1; y <= i; y++) {
                    System.out.print(" ");
                }
                System.out.println("*");
            }
            for (int t = 10; t >= 1; t--) {
                for (int z = 1; z <= t; z++) {
                    System.out.print(" ");
                }
                System.out.println("*");
            }
        }
    }
}
