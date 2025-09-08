package Etapa2;
import javax.swing.JOptionPane;
public class C08EX12 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        String codigoStr, qtdVendasStr;
        int qtd1 = 0, qtd2 = 0, qtd3 = 0, qtd4 = 0, qtd5 = 0;
        double valorTot;

        for (int i = 1; i <= 1000; i++){

            codigoStr = JOptionPane.showInputDialog(null,
                    "Insira o código do produto:",
                    "",
                    JOptionPane.QUESTION_MESSAGE);
            int codigo = Integer.valueOf(codigoStr);

            qtdVendasStr = JOptionPane.showInputDialog(null,
                    "Insira a quantidade de vendas:",
                    "",
                    JOptionPane.QUESTION_MESSAGE);
            int qtdVendas = Integer.valueOf(qtdVendasStr);

            switch (codigo){
                case 1 -> {
                    qtd1 = qtdVendas;
                    break;
                }
                case 2 -> {
                    qtd2 = qtdVendas;
                    break;
                }
                case 3 -> {
                    qtd3 = qtdVendas;
                    break;
                }
                case 4 -> {
                    qtd4 = qtdVendas;
                    break;
                }
                case 5 -> {
                    qtd5 = qtdVendas;
                    break;
                }
            }
        }
        valorTot = qtd1 * 1565 + qtd2 * 1890 + qtd3 * 2150 + qtd4 * 2963 + qtd5 * 3750;

        JOptionPane.showMessageDialog(null,
                "O valor total é "+valorTot,
                "",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
