package Etapa2;
import javax.swing.JOptionPane;
public class C08EX08 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        String notaFStr, faltasStr;
        double media, soma = 0;
        int cont = 0, faltou16 = 0;

        for (int i = 1; i <= 3; i++){
            notaFStr = JOptionPane.showInputDialog(null,
                    "Insira sua nota:",
                    "",
                    JOptionPane.QUESTION_MESSAGE);
            double notaF = Double.valueOf(notaFStr);

            faltasStr = JOptionPane.showInputDialog(null,
                    "Insira o número de faltas:",
                    "",
                    JOptionPane.QUESTION_MESSAGE);
            int faltas = Integer.valueOf(faltasStr);


            if (notaF >= 65 && faltas <= 16){
                cont++;
                soma += notaF;
                JOptionPane.showMessageDialog(null,
                        "APROVADO",
                        "",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null,
                        "REPROVADO",
                        "",
                        JOptionPane.ERROR_MESSAGE);
            }


            if (faltas > 16){
                faltou16++;
            }
        }

        media = (float) soma / cont;
        JOptionPane.showMessageDialog(null,
                "A média geral dos aprovados foi ====>  "+media+"\n\nA quantidade de alunos com mais de 16 faltas foi ====>  "+faltou16,
                "",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
