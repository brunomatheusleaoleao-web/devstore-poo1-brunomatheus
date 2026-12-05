package br.com.devstore.app;

import javax.swing.JOptionPane;
import br.com.devstore.model.*;
import br.com.devstore.service.*;



public class PrincipalDevStore {

    public static void main(String[] args) {

        GerenciadorEstoque estoque = new GerenciadorEstoque(10);
        GerenciadorArquivo arquivo = new GerenciadorArquivo();
        GerenciadorGalpao galpao = new GerenciadorGalpao(3,3);
        try {
            for (Produto p : arquivo.carregarEstoque()) {
                estoque.adicionarProduto(p);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return;
        }

        while (true) {

            String opcao = JOptionPane.showInputDialog(
                "DEVSTORE - SISTEMA DE ESTOQUE\n\n"
                + "1 - Cadastrar produto\n"
                + "2 - Listar produtos\n"
                + "3 - Buscar produto\n"
                + "4 - Remover produto\n"
                + "5 - Realizar venda\n"
                + "6 - Ordenar por preco\n"
                + "7 - Ordenar por nome\n"
                + "8 - Alocar produto no galpao\n"
                + "9 - Exibir mapa do galpao\n"
                + "10 - Buscar localizacao\n"
                + "0 - Salvar e sair"
                );

            try {

                if (opcao == null || opcao.equals("0")) {
                    arquivo.salvarEstoque(estoque.getProdutos());
                    break;
                }

                switch (opcao) {

                    case "1":
                        cadastrarProduto(estoque);
                        break;

                    case "2":
                        listarProdutos(estoque);
                        break;

                    case "3":
                        int codigo = Integer.parseInt(
                            JOptionPane.showInputDialog("Codigo:")
                        );

                        Produto p = estoque.buscarPorCodigo(codigo);

                        if (p != null) {
                            JOptionPane.showMessageDialog(null,
                                p.getNome() + "\nR$ "
                                + p.calcularPrecoFinal());
                        } else {
                            JOptionPane.showMessageDialog(null,
                                "Produto nao encontrado.");
                        }
                        break;

                    case "4":
                        int remover = Integer.parseInt(
                            JOptionPane.showInputDialog("Codigo:")
                        );

                        JOptionPane.showMessageDialog(null,
                            estoque.removerProduto(remover)
                            ? "Produto removido."
                            : "Produto nao encontrado.");
                        break;

                    case "5":
                        int cod = Integer.parseInt(
                            JOptionPane.showInputDialog("Codigo:")
                        );

                        int qtd = Integer.parseInt(
                            JOptionPane.showInputDialog("Quantidade:")
                        );

                        estoque.venderProduto(cod, qtd);

                        JOptionPane.showMessageDialog(null,
                            "Venda realizada com sucesso!");
                        break;

                        case "6":
    JOptionPane.showMessageDialog(null, "Antes da ordenacao:");
    listarProdutos(estoque);

    estoque.ordenarPorPreco();

    JOptionPane.showMessageDialog(null, "Depois da ordenacao:");
    listarProdutos(estoque);
    break;

case "7":
    JOptionPane.showMessageDialog(null, "Antes da ordenacao:");
    listarProdutos(estoque);

    estoque.ordenarPorNome();

    JOptionPane.showMessageDialog(null, "Depois da ordenacao:");
    listarProdutos(estoque);
    break;
                        case "8": {
    int codigoGalpao = Integer.parseInt(
        JOptionPane.showInputDialog("Codigo do produto:"));

    Produto produtoGalpao = estoque.buscarPorCodigo(codigoGalpao);

    if (produtoGalpao == null) {
        JOptionPane.showMessageDialog(null, "Produto nao encontrado.");
        break;
    }

    int corredor = Integer.parseInt(
        JOptionPane.showInputDialog("Corredor (0 a 2):"));

    int prateleira = Integer.parseInt(
        JOptionPane.showInputDialog("Prateleira (0 a 2):"));

    if (galpao.alocarProduto(produtoGalpao, corredor, prateleira)) {
        JOptionPane.showMessageDialog(null, "Produto alocado!");
    } else {
        JOptionPane.showMessageDialog(null, "Posicao invalida ou ocupada.");
    }

    break;
}

case "9":
    galpao.exibirMapaGalpao();
    JOptionPane.showMessageDialog(null, "Mapa exibido no console.");
    break;

case "10": {
    int codigoGalpao = Integer.parseInt(
        JOptionPane.showInputDialog("Codigo do produto:"));

    galpao.buscarLocalizacao(codigoGalpao );
    JOptionPane.showMessageDialog(null, "Consulte o console.");
    break;
}

                    default:
                        JOptionPane.showMessageDialog(null,
                            "Opcao invalida.");
                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,
                    "Erro: " + e.getMessage());
            }
        }
    }

    private static void cadastrarProduto(GerenciadorEstoque estoque) {

        String tipo = JOptionPane.showInputDialog(
            "1 - Eletronico\n2 - Vestuario");

        if (!"1".equals(tipo) && !"2".equals(tipo)) {
            return;
        }

        int codigo = Integer.parseInt(
            JOptionPane.showInputDialog("Codigo:"));

        String nome = JOptionPane.showInputDialog("Nome:");

        if (nome == null || nome.isBlank()) {
            return;
        }

        double preco = Double.parseDouble(
            JOptionPane.showInputDialog("Preco:"));

        int quantidade = Integer.parseInt(
            JOptionPane.showInputDialog("Quantidade:"));

        Produto produto;

        if (tipo.equals("1")) {

            int garantia = Integer.parseInt(
                JOptionPane.showInputDialog("Garantia em meses:"));

            produto = new Eletronico(
                codigo, nome, preco, quantidade, garantia);
                String voltagem = JOptionPane.showInputDialog("Voltagem:");

if (voltagem == null) {
    return;
}

((Eletronico) produto).setVoltagem(voltagem);
        } else {

            String tamanho = JOptionPane.showInputDialog("Tamanho:");
            String cor = JOptionPane.showInputDialog("Cor:");

            if (tamanho == null || cor == null) {
                return;
            }

            produto = new Vestuario(
                codigo, nome, preco, quantidade, tamanho, cor);
                String material = JOptionPane.showInputDialog("Material:");

if (material == null) {
    return;
}

((Vestuario) produto).setMaterial(material);
        }

        JOptionPane.showMessageDialog(null,
            estoque.adicionarProduto(produto)
            ? "Produto cadastrado!"
            : "Nao foi possivel cadastrar.");
    }

    private static void listarProdutos(GerenciadorEstoque estoque) {

        String lista = "";

        for (Produto p : estoque.getProdutos()) {

            lista += "Codigo: " + p.getCodigo()
                + "\nNome: " + p.getNome()
                + "\nPreco: R$ " + p.calcularPrecoFinal()
                + "\nQuantidade: " + p.getQuantidadeEstoque()
                + "\n--------------------\n";
        }

        JOptionPane.showMessageDialog(null,
            lista.isEmpty() ? "Estoque vazio." : lista);
    }
}