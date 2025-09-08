package Etapa2;
import javax.swing.JOptionPane;
public class C08EX14 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        String nStr, simbolo, serie="";

        simbolo = JOptionPane.showInputDialog(null,
                "Insira  símbolo:",
                "",
                JOptionPane.QUESTION_MESSAGE);

        nStr = JOptionPane.showInputDialog(null,
                "Insira um número entre 1 e 20:",
                "Matheus gay",
                JOptionPane.QUESTION_MESSAGE);
        int n = Integer.parseInt(nStr);

         for (int i = 1; i <= n; i++){

             for (int t = 1; t <= n; t++){
                 serie += simbolo;
             }
             serie += "\n";
         }
         JOptionPane.showMessageDialog(null,
                 serie,
                 "",
                 JOptionPane.INFORMATION_MESSAGE);
    }
}
