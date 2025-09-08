package Etapa2;

public class C09EX11E {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        double num, den, serie=0;

        for (int aux=1; aux<=100; aux++) {
            num = Math.pow(aux,2) * Math.sqrt(aux*2+3);
            den = Math.pow(aux+1, aux);
            serie += num / den;
        }
        serie = (2/3.0)*serie;
        System.out.print("Valor da Série = "+serie);

    }
}
