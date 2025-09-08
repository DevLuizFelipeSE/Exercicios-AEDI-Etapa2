package Etapa2;

public class C09EX13 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        double den, serie=0;

        for (int aux=1; aux<=10; aux++) {

            double num=1;
            for (int y = aux; y>= 1; y--) {
                num *= y;
            }

            den = Math.pow(2, aux)-1;
            if (aux % 2 != 0) {
                serie += num / den;
            } else {
                serie -= num / den;
            }
        }
//        serie = ;
        System.out.print("Valor da Série = "+serie);


    }
}
