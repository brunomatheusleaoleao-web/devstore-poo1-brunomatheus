package br.com.devstore.service;

import br.com.devstore.model.Produto;

public class GerenciadorGalpao {

    private Produto[][] galpao;

    public GerenciadorGalpao(int corredores, int prateleiras) {
        galpao = new Produto[Math.max(1, corredores)][Math.max(1, prateleiras)];
    }

    private boolean coordenadaValida(int corredor, int prateleira) {
        return corredor >= 0 && corredor < galpao.length
            && prateleira >= 0 && prateleira < galpao[corredor].length;
    }

    public boolean alocarProduto(Produto p, int corredor, int prateleira) {
        if (p == null || !coordenadaValida(corredor, prateleira)) {
            return false;
        }

        if (galpao[corredor][prateleira] != null) {
            return false;
        }

        galpao[corredor][prateleira] = p;
        return true;
    }

    public boolean removerProdutoDoGalpao(int corredor, int prateleira) {
        if (!coordenadaValida(corredor, prateleira)) {
            return false;
        }

        if (galpao[corredor][prateleira] == null) {
            return false;
        }

        galpao[corredor][prateleira] = null;
        return true;
    }

    public void exibirMapaGalpao() {
        for (int i = 0; i < galpao.length; i++) {
            System.out.print("Corredor " + i + ": ");

            for (int j = 0; j < galpao[i].length; j++) {
                if (galpao[i][j] == null) {
                    System.out.print("[LIVRE] ");
                } else {
                    System.out.print("[OCUPADO] ");
                }
            }

            System.out.println();
        }
    }

    public void buscarLocalizacao(int codigo) {
        for (int i = 0; i < galpao.length; i++) {
            for (int j = 0; j < galpao[i].length; j++) {
                if (galpao[i][j] != null
                    && galpao[i][j].getCodigo() == codigo) {

                    System.out.println("Corredor: " + i);
                    System.out.println("Prateleira: " + j);
                    return;
                }
            }
        }

        System.out.println("Produto nao encontrado.");
    }
}