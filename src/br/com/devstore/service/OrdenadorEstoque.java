package br.com.devstore.service;

import br.com.devstore.model.Produto;

public class OrdenadorEstoque {

    public static void ordenarEstoquePorPreco(Produto[] produtos, int total) {

        for (int i = 0; i < total - 1; i++) {
            for (int j = 0; j < total - 1 - i; j++) {

                if (produtos[j].calcularPrecoFinal() >
                    produtos[j + 1].calcularPrecoFinal()) {

                    Produto temp = produtos[j];
                    produtos[j] = produtos[j + 1];
                    produtos[j + 1] = temp;
                }
            }
        }
    }

    public static void ordenarEstoquePorNome(Produto[] produtos, int total) {

        for (int i = 0; i < total - 1; i++) {

            int menor = i;

            for (int j = i + 1; j < total; j++) {
                if (produtos[j].getNome().compareToIgnoreCase(
                    produtos[menor].getNome()) < 0) {

                    menor = j;
                }
            }

            if (menor != i) {
                Produto temp = produtos[i];
                produtos[i] = produtos[menor];
                produtos[menor] = temp;
            }
        }
    }
}
