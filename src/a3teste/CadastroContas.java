package a3teste;

import javax.swing.JOptionPane;

public class CadastroContas {

      static void cadastrarConta(){
        int opcao = Integer.parseInt(JOptionPane.showInputDialog(null, "Cadastro de Contas\n 1 • Inclusão\n 2 • Alteração\n 3 • Consulta\n 4 • Exclusão\n 0 • Retornar"));
        
        switch (opcao) {
            case 1:
                JOptionPane.showMessageDialog(null,"Inclusão");
            break;
            case 2:
                JOptionPane.showMessageDialog(null,"Alteração");
            break;
            case 3:
                JOptionPane.showMessageDialog(null,"Consulta");
            break;
            case 4:
                excluirConta ();
            break; 
            case 0:
                JOptionPane.showMessageDialog(null,"Retornar");
            break;
        }
      
    }
    static void excluirConta(){
        String texto = JOptionPane.showInputDialog("Número do documento para excluir:");
        if (texto == null) {
            return; 
}
        int documento = Integer.parseInt(texto);

        int posicao = DadosContas.procurarDocumento(documento);
        if (posicao == -1) {
            JOptionPane.showMessageDialog(null, "Conta não encontrada.");
            return;
}

        int resposta = JOptionPane.showConfirmDialog(null,
                "Excluir a conta " + DadosContas.descricoes[posicao] + "?",
                "Confirmação", JOptionPane.YES_NO_OPTION);
        if (resposta != JOptionPane.YES_OPTION) {
            return;
}


        for (int i = posicao; i < DadosContas.quantidade - 1; i = i + 1) {
            DadosContas.documentos[i] = DadosContas.documentos[i + 1];
            DadosContas.descricoes[i] = DadosContas.descricoes[i + 1];
            DadosContas.beneficiarios[i] = DadosContas.beneficiarios[i + 1];
            DadosContas.valores[i] = DadosContas.valores[i + 1];
            DadosContas.vencimentos[i] = DadosContas.vencimentos[i + 1];
            DadosContas.saldodevedor[i] = DadosContas.saldodevedor[i + 1];
       }

        DadosContas.quantidade = DadosContas.quantidade - 1; 
        JOptionPane.showMessageDialog(null, "Conta excluída.");
        }

}
       
package a3teste;

import javax.swing.JOptionPane;
import java.time.LocalDate;

public class a3teste {

    public static void main(String[] args) {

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
                    relatorios.menu();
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
