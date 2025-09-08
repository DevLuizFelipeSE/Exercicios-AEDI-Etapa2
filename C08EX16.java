package Etapa2;
import javax.swing.JOptionPane;
public class C08EX16 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        int cont = 0, soma = 0, media;

        for (int i=1000; i<=2000; i++){

            if (i % 2 != 0){
                soma += i;
                cont++;
            }

        }

        media = soma / cont;

        JOptionPane.showMessageDialog(null,
                "A média dos números ímpares entre 1000 e 2000 é "+media,
                "",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
