package br.com.devstore.service;

import java.util.ArrayList;
import br.com.devstore.model.Produto;
import br.com.devstore.exception.CodigoInvalidoException;
import br.com.devstore.exception.EstoqueEsgotadoException;

public class GerenciadorEstoque {

    private ArrayList<Produto> produtos;

    public GerenciadorEstoque(int capacidade) {
        produtos = new ArrayList<>(capacidade);
    }

    public boolean adicionarProduto(Produto produto) {

        if (produto == null) {
            return false;
        }

        if (buscarPorCodigo(produto.getCodigo()) != null) {
            return false;
        }

        produtos.add(produto);
        return true;
    }

    public void listarProdutos() {

        for (Produto produto : produtos) {

            System.out.println(produto.getCodigo());
            System.out.println(produto.getNome());
            System.out.println(produto.calcularPrecoFinal());
            System.out.println(produto.getQuantidadeEstoque());
            System.out.println("----------------");
        }
    }

    public Produto buscarPorCodigo(int codigo) {

        for (Produto produto : produtos) {

            if (produto.getCodigo() == codigo) {
                return produto;
            }
        }

        return null;
    }

    public boolean removerProduto(int codigo) {

        Produto produto = buscarPorCodigo(codigo);

        if (produto != null) {
            produtos.remove(produto);
            return true;
        }

        return false;
    }

    public void ordenarPorPreco() {

        Produto[] vetor = produtos.toArray(new Produto[0]);

        OrdenadorEstoque.ordenarEstoquePorPreco(vetor, vetor.length);

        produtos.clear();

        for (Produto produto : vetor) {
            produtos.add(produto);
        }
    }

    public void ordenarPorNome() {

        Produto[] vetor = produtos.toArray(new Produto[0]);

        OrdenadorEstoque.ordenarEstoquePorNome(vetor, vetor.length);

        produtos.clear();

        for (Produto produto : vetor) {
            produtos.add(produto);
        }
    }

    public void venderProduto(int codigo, int quantidade)
        throws CodigoInvalidoException, EstoqueEsgotadoException {

    Produto produto = buscarPorCodigo(codigo);

    if (produto == null) {
        throw new CodigoInvalidoException("Produto nao encontrado.");
    }

    if (quantidade <= 0) {
        throw new IllegalArgumentException("Quantidade invalida.");
    }

    if (produto.getQuantidadeEstoque() < quantidade) {
        throw new EstoqueEsgotadoException("Estoque insuficiente.");
    }

    produto.setQuantidadeEstoque(
        produto.getQuantidadeEstoque() - quantidade
    );

    System.out.println("Venda realizada com sucesso.");
    }
    public ArrayList<Produto> getProdutos() {
    return new ArrayList<>(produtos);
    }
}
