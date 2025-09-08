package Etapa2;

public class C09EX10D {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        double num, den, serie=0;

        for (int aux=1; aux<=100; aux++) {
            num = aux + (aux-1);
            den = Math.pow(aux,2);
            serie += num / den;
        }
//        serie = ;
        System.out.print("Valor da Série = "+serie);

    }
}
