package Etapa2;

public class C08EX27 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        for (int t = 0; t < 10; t++) {
            for (int i = 1; i <= Math.pow(2, 7); i *= 2) {
                for (int y = 0; y < i; y++) {
                    System.out.print("*");
                }
                System.out.println();
            }

            for (int i = (int) Math.pow(2, 6); i != 0; i /= 2) {
                for (int x = 0; x < i; x++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }
}
