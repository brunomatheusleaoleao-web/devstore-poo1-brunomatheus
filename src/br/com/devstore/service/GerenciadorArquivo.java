package br.com.devstore.service;

import java.io.*;
import java.util.ArrayList;
import br.com.devstore.model.*;

public class GerenciadorArquivo {

    private static final String ARQUIVO = "dados/estoque_devstore.txt";

    public void salvarEstoque(ArrayList<Produto> produtos)
            throws IOException {

        new File("dados").mkdirs();

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(ARQUIVO))) {

            for (Produto p : produtos) {

                String linha = p.getCodigo() + ";"
                        + p.getNome() + ";"
                        + p.getPrecoBase() + ";"
                        + p.getQuantidadeEstoque();

                if (p instanceof Eletronico) {

                    Eletronico e = (Eletronico) p;

                    linha += ";ELETRONICO;"
                            + e.getGarantiaMeses() + ";"
                            + e.getVoltagem();

                } else if (p instanceof Vestuario) {

                    Vestuario v = (Vestuario) p;

                    linha += ";VESTUARIO;"
                            + v.getTamanho() + ";"
                            + v.getCor() + ";"
                            + v.getDescontoPercentual() + ";"
                            + v.getMaterial();
                }

                writer.write(linha);
                writer.newLine();
            }
        }
    }

    public ArrayList<Produto> carregarEstoque()
            throws IOException {

        ArrayList<Produto> produtos = new ArrayList<>();

        if (!new File(ARQUIVO).exists()) {
            return produtos;
        }

        try (BufferedReader reader =
                new BufferedReader(new FileReader(ARQUIVO))) {

            String linha;

            while ((linha = reader.readLine()) != null) {

                String[] dados = linha.split(";", -1);

                int codigo = Integer.parseInt(dados[0]);
                String nome = dados[1];
                double preco = Double.parseDouble(dados[2]);
                int quantidade = Integer.parseInt(dados[3]);

                if (dados[4].equals("ELETRONICO")) {

                    Eletronico e = new Eletronico(
                            codigo, nome, preco, quantidade,
                            Integer.parseInt(dados[5]));

                    if (dados.length > 6) {
                        e.setVoltagem(dados[6]);
                    }

                    produtos.add(e);

                } else if (dados[4].equals("VESTUARIO")) {

                    Vestuario v = new Vestuario(
                            codigo, nome, preco, quantidade,
                            dados[5], dados[6]);

                    v.aplicarCupomDesconto(
                            Double.parseDouble(dados[7]));

                    if (dados.length > 8) {
                        v.setMaterial(dados[8]);
                    }

                    produtos.add(v);
                }
            }
        }

        return produtos;
    }
}
