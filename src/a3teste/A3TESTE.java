package a3teste;

import javax.swing.JOptionPane;
import java.time.LocalDate;
import java.util.Scanner;

public class a3teste {
    static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Conta de teste
        DadosContas.documentos[0] = 13;
        DadosContas.descricoes[0] = "Internet";
        DadosContas.beneficiarios[0] = "Claro";
        DadosContas.valores[0] = 314;
        DadosContas.saldodevedor[0] = 128;
        DadosContas.vencimentos[0] = LocalDate.parse("2026-12-25");
        DadosContas.quantidade = 1;

        int opcao;

        do {
            String entrada = JOptionPane.showInputDialog(
                null,
                " Menu Principal " +
                "\n\n 1 • Cadastro de contas" +
                " \n 2 • Baixa de contas" +
                " \n 3 • Relatórios" +
                " \n 0 • Finalizar"
            );

            if (entrada == null) {
                opcao = 0;
            } else {
                opcao = Integer.parseInt(entrada);
            }

            switch (opcao) {
                case 1:
                    CadastroContas.cadastrarConta();
                    break;

                case 2:
                    baixa_contas.baixa_contas();
                    break;

                case 3:
                    JOptionPane.showMessageDialog(null, "3 • Relatórios");
                    break;

                case 0:
                    JOptionPane.showMessageDialog(null, "0 • Finalizar");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida!");
                    break;
            }
        } while (opcao != 0);
    }
}
