package Etapa2;

public class C09EX01 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        double num, den, serie=0;
        for (int aux=1; aux<=38; aux++) {
            num = (38 - aux) * (39 - aux);
            den = aux;
            serie += num / den;
        }
//        serie = ?;
        System.out.print("Valor da Série = "+serie);

    }
}
