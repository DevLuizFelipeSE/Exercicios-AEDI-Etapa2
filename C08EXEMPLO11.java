package Etapa2;
import javax.swing.JOptionPane;
public class C08EXEMPLO11 {

    public static void main(String[] args) {

        String numero;
        int soma = 0, cont = 0;
        double media;

        for (int aux = 1; aux <= 5; aux++){
            numero = JOptionPane.showInputDialog(null,
                    "Insira um número:",
                    "",
                    JOptionPane.QUESTION_MESSAGE);
            int num = Integer.valueOf(numero);

            if (num >= 0 && num <= 100){
                soma += num;
                cont++;
            }
        }
        if (cont > 0){
            media = (float) soma / cont;
            JOptionPane.showMessageDialog(null,
                    "A média é igual a "+media,
                    "",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null,
                    "Não tem números entre 1 e 100");
        }
    }
}
