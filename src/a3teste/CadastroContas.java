package a3teste;

import javax.swing.JOptionPane;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class CadastroContas {

      static void cadastrarConta(){
        int opcao = Integer.parseInt(JOptionPane.showInputDialog(null, "Cadastro de Contas\n 1 • Inclusão\n 2 • Alteração\n 3 • Consulta\n 4 • Exclusão\n 0 • Retornar"));
        
        switch (opcao) {
            case 1:
                incluirConta();
            break;
            case 2:
                alterarConta();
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
    static void incluirConta() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String repetir = "S";

        while (repetir.equalsIgnoreCase("S")) {
            if (DadosContas.quantidade >= DadosContas.documentos.length) {
                JOptionPane.showMessageDialog(null, "Limite de contas atingido!");
                break;
            }

            String entradaDoc = JOptionPane.showInputDialog(null, "Digite o número do documento (ex: 101):");
            if (entradaDoc == null) {
                return;
            }

            int doc;
            try {
                doc = Integer.parseInt(entradaDoc.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Documento inválido! Digite um número inteiro.");
                continue;
            }

            if (doc <= 0) {
                JOptionPane.showMessageDialog(null, "O documento deve ser maior que zero.");
                continue;
            }

            if (DadosContas.buscarDocumento(doc) != -1) {
                JOptionPane.showMessageDialog(null, "Esse documento já está cadastrado!");
                continue;
            }

            String descricao = JOptionPane.showInputDialog(null, "Digite a descrição (ex: Energia elétrica):");
            if (descricao == null || descricao.trim().equals("")) {
                JOptionPane.showMessageDialog(null, "Descrição inválida!");
                return;
            }

            String beneficiario = JOptionPane.showInputDialog(null, "Digite o beneficiário (ex: Celesc):");
            if (beneficiario == null || beneficiario.trim().equals("")) {
                JOptionPane.showMessageDialog(null, "Beneficiário inválido!");
                return;
            }

            double valor = 0;
            while (valor <= 0) {
                String entradaValor = JOptionPane.showInputDialog(null, "Digite o valor (ex: 250.00):");
                if (entradaValor == null) {
                    return;
                }
                try {
                    valor = Double.parseDouble(entradaValor.trim().replace(",", "."));
                    if (valor <= 0) {
                        JOptionPane.showMessageDialog(null, "O valor deve ser maior que zero!");
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Valor inválido! Digite um número.");
                }
            }

            LocalDate dataVenc = null;
            while (dataVenc == null) {
                String entradaData = JOptionPane.showInputDialog(null, "Digite o vencimento (dd/MM/aaaa):");
                if (entradaData == null) {
                    return;
                }
                try {
                    dataVenc = LocalDate.parse(entradaData.trim(), formato);
                } catch (DateTimeParseException e) {
                    JOptionPane.showMessageDialog(null, "Data inválida! Use o formato dd/MM/aaaa.");
                }
            }

            int pos = DadosContas.quantidade;
            DadosContas.documentos[pos] = doc;
            DadosContas.descricoes[pos] = descricao.trim();
            DadosContas.beneficiarios[pos] = beneficiario.trim();
            DadosContas.valores[pos] = valor;
            DadosContas.vencimentos[pos] = dataVenc;
            DadosContas.saldodevedor[pos] = valor;
            DadosContas.quantidade++;

            JOptionPane.showMessageDialog(null, "Conta cadastrada com sucesso!");

            String resp = JOptionPane.showInputDialog(null, "Deseja cadastrar outra conta? (S/N)");
            if (resp != null && resp.trim().equalsIgnoreCase("S")) {
                repetir = "S";
            } else {
                repetir = "N";
            }
        }
    }

    static void alterarConta() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        String entradaDoc = JOptionPane.showInputDialog(null, "Digite o número do documento para alterar:");
        if (entradaDoc == null) {
            return;
        }

        int doc;
        try {
            doc = Integer.parseInt(entradaDoc.trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Documento inválido! Digite um número inteiro.");
            return;
        }

        int idx = DadosContas.buscarDocumento(doc);
        if (idx == -1) {
            JOptionPane.showMessageDialog(null, "Conta não encontrada!");
            return;
        }

        String novaDescricao = JOptionPane.showInputDialog(
                null,
                "Descrição atual: " + DadosContas.descricoes[idx] + "\nDigite a nova descrição:"
        );
        if (novaDescricao == null || novaDescricao.trim().equals("")) {
            JOptionPane.showMessageDialog(null, "Descrição inválida!");
            return;
        }

        String novoBeneficiario = JOptionPane.showInputDialog(
                null,
                "Beneficiário atual: " + DadosContas.beneficiarios[idx] + "\nDigite o novo beneficiário:"
        );
        if (novoBeneficiario == null || novoBeneficiario.trim().equals("")) {
            JOptionPane.showMessageDialog(null, "Beneficiário inválido!");
            return;
        }

        double novoValor = 0;
        while (novoValor <= 0) {
            String entradaValor = JOptionPane.showInputDialog(
                    null,
                    "Valor atual: " + DadosContas.valores[idx] + "\nDigite o novo valor (ex: 250.00):"
            );
            if (entradaValor == null) {
                return;
            }
            try {
                novoValor = Double.parseDouble(entradaValor.trim().replace(",", "."));
                if (novoValor <= 0) {
                    JOptionPane.showMessageDialog(null, "O valor deve ser maior que zero!");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Valor inválido! Digite um número.");
            }
        }

        LocalDate novaData = null;
        while (novaData == null) {
            String entradaData = JOptionPane.showInputDialog(
                    null,
                    "Vencimento atual: " + DadosContas.vencimentos[idx].format(formato) + "\nDigite o novo vencimento (dd/MM/aaaa):"
            );
            if (entradaData == null) {
                return;
            }
            try {
                novaData = LocalDate.parse(entradaData.trim(), formato);
            } catch (DateTimeParseException e) {
                JOptionPane.showMessageDialog(null, "Data inválida! Use o formato dd/MM/aaaa.");
            }
        }

        double diferencaValor = novoValor - DadosContas.valores[idx];
        DadosContas.descricoes[idx] = novaDescricao.trim();
        DadosContas.beneficiarios[idx] = novoBeneficiario.trim();
        DadosContas.valores[idx] = novoValor;
        DadosContas.vencimentos[idx] = novaData;
        DadosContas.saldodevedor[idx] = DadosContas.saldodevedor[idx] + diferencaValor;
        if (DadosContas.saldodevedor[idx] < 0) {
            DadosContas.saldodevedor[idx] = 0;
        }

        JOptionPane.showMessageDialog(null, "Conta alterada com sucesso!");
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
