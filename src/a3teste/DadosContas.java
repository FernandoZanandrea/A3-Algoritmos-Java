package a3teste;

import java.time.LocalDate;

// Vetores compartilhados pelo Cadastro, Baixa e Relatorios.
public class DadosContas {

    public static final int TOTAL = 100;
    public static int quantidade = 0;

    public static int[] documentos = new int[TOTAL];
    public static String[] descricoes = new String[TOTAL];
    public static String[] beneficiarios = new String[TOTAL];
    public static double[] valores = new double[TOTAL];
    public static LocalDate[] vencimentos = new LocalDate[TOTAL];
    public static double[] saldodevedor = new double[TOTAL];

    // Retorna a posicao do documento, ou -1 quando nao existe.
    public static int procurarDocumento(int documento) {
        for (int i = 0; i < quantidade; i = i + 1) {
            if (documentos[i] == documento) {
                return i;
            }
        }
        return -1;
    }
}
