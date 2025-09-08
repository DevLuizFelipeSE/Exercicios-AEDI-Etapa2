package Etapa2;
import javax.swing.JOptionPane;
import java.awt.*;

public class C08EX07 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        String nome, idadeStr;
        double media;
        int ate12 = 0, acima30 = 0, soma = 0, cont = 0;

        for (int i = 1; i <= 50; i++){
            nome = JOptionPane.showInputDialog(null,
                    "Insira seu nome:",
                    "",
                    JOptionPane.QUESTION_MESSAGE);

            idadeStr = JOptionPane.showInputDialog(null,
                    "insira sua idade:",
                    "",
                    JOptionPane.QUESTION_MESSAGE);
            int idade = Integer.valueOf(idadeStr);

            cont++;
            soma += idade;

            if (idade <= 12){
                ate12++;
            }
            if (idade > 30){
                acima30++;
            }
        }
        media = (float) soma / cont;
        JOptionPane.showMessageDialog(null,
                "A quantidade de alunos até 12 anos é ====>  "+ate12+"\n\nA quantidade de alunos acima de 30 anos é ====>  "+acima30+"\n\nA média da idade da turma é ====>  "+ String.format("%1.1f", media),
                "",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
