package Etapa2;

public class C08EX28 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        int num, soma=0, cont=0;
         for (int i=1; i<=100; i++){
             num = i * (i+1) * (i+2);
             if (num <= 1000){
                 System.out.println(num);
                 soma+=num;
                 cont++;
             }else {
                 break;
             }
         }

         double media = (float) soma / cont;
        System.out.println(media);
    }
}
