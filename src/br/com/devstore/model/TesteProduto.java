package br.com.devstore.model;
import br.com.devstore.service.GerenciadorEstoque;
import br.com.devstore.service. GerenciadorGalpao; 
import br.com.devstore.exception.CodigoInvalidoException;
import br.com.devstore.exception.EstoqueEsgotadoException;
import br.com.devstore.service.GerenciadorArquivo;
import java.io.IOException;

public class TesteProduto { 
    public static void main(String[] args){
        Produto produto = new Eletronico(1, "Notebook", 2500.00, 10, 12);

        System.out.println(produto.getCodigo());
        System.out.println(produto.getNome()); 
        System.out.println(produto.getPrecoBase()); 
        System.out.println(produto.getQuantidadeEstoque());

        produto.setPrecoBase(3000.00);
        produto.setQuantidadeEstoque(15);

        System.out.println(produto.getPrecoBase()); 
        System.out.println(produto.getQuantidadeEstoque()); 

        produto.setPrecoBase( -500.00);
        produto.setQuantidadeEstoque(-10);

        System.out.println(produto.getPrecoBase()); 
        System.out.println(produto.getQuantidadeEstoque());

        Eletronico eletronico = new Eletronico(2, "Celular", 1500.00, 20, 12); 

        System.out.println(eletronico.getCodigo()); 
        System.out.println(eletronico.getNome()); 
        System.out.println(eletronico.getPrecoBase()); 
        System.out.println(eletronico.getQuantidadeEstoque());

        System.out.println(eletronico.getGarantiaMeses()); 

        eletronico.setGarantiaMeses(24); 
        System.out.println(eletronico.getGarantiaMeses()); 

        eletronico.setGarantiaMeses(-5);
        System.out.println(eletronico.getGarantiaMeses()); 

        Vestuario vestuario = new Vestuario(3, "Camiseta", 89.90, 30, "GG", "Preta");
        System.out.println(vestuario.getCodigo());
        System.out.println(vestuario.getNome());
        System.out.println(vestuario.getPrecoBase());
        System.out.println(vestuario.getQuantidadeEstoque());
        System.out.println(vestuario.getTamanho());
        System.out.println(vestuario.getCor());

        Produto p1 = new Eletronico (4, "Monitor", 1000.00, 10, 12); 

        Produto p2 = new Vestuario (5, "Moletom", 200.00, 30, "G", "Preto"); 

        System.out.println(p1.calcularPrecoFinal());
        System.out.println(p2.calcularPrecoFinal());

        Produto[] estoque = new Produto[5]; 

        estoque[0] = p1;
        estoque[1] = p2;

        System.out.println(estoque[0].getNome()); 
        System.out.println(estoque[1].getNome());

        for (int i = 0; i < estoque.length; i++) {
            if (estoque[i] != null) {
                System.out.println(estoque[i].getNome());

                System.out.println(estoque[i].calcularPrecoFinal());
            }
        }

        GerenciadorEstoque gerenciador = new GerenciadorEstoque(5);

        System.out.println(gerenciador.adicionarProduto(p1));
        System.out.println(gerenciador.adicionarProduto(p2));

        gerenciador.listarProdutos();

        System.out.println(gerenciador.adicionarProduto(p1));

        Produto encontrado = gerenciador.buscarPorCodigo(5);

        if (encontrado != null) {
        System.out.println(encontrado.getNome());
        }

        GerenciadorGalpao galpao = new GerenciadorGalpao(3, 3);

        galpao.alocarProduto(p1, 0, 0);
        galpao.alocarProduto(p2, 1, 2);

        galpao.exibirMapaGalpao();

        System.out.println("Antes da ordenacao:");
        gerenciador.listarProdutos();

        System.out.println("Ordenado por preco:");
        gerenciador.ordenarPorPreco();
        gerenciador.listarProdutos();

        System.out.println("Ordenado por nome:");
        gerenciador.ordenarPorNome();
        gerenciador.listarProdutos();

        System.out.println("NOTA FISCAL:");
    p1.gerarNotaFiscal();

    if (p2 instanceof Vestuario) {
    Vestuario roupa = (Vestuario) p2;
    roupa.aplicarCupomDesconto(20);

    System.out.println("Preco com cupom:");
    System.out.println(roupa.calcularPrecoFinal());
    }

    System.out.println("TESTE DE REMOCAO:");

    System.out.println(gerenciador.removerProduto(4));

    System.out.println("ESTOQUE APOS REMOCAO:");

    gerenciador.listarProdutos();

    System.out.println("TESTE DE EXCECOES:");

try {
    gerenciador.venderProduto(99, 1);
} catch (CodigoInvalidoException | EstoqueEsgotadoException e) {
    System.out.println(e.getMessage());
}

try {
    gerenciador.venderProduto(5, 100);
} catch (CodigoInvalidoException | EstoqueEsgotadoException e) {
    System.out.println(e.getMessage());
}

try {
    gerenciador.venderProduto(5, 2);
} catch (CodigoInvalidoException | EstoqueEsgotadoException e) {
    System.out.println(e.getMessage());
}

gerenciador.listarProdutos();

GerenciadorArquivo arquivo = new GerenciadorArquivo();

try {
    arquivo.salvarEstoque(gerenciador.getProdutos());

    System.out.println("Estoque salvo com sucesso!");

    GerenciadorEstoque recuperado = new GerenciadorEstoque(5);

    for (Produto p : arquivo.carregarEstoque()) {
        recuperado.adicionarProduto(p);
    }

    System.out.println("ESTOQUE RECUPERADO:");
    recuperado.listarProdutos();

} catch (IOException e) {
    System.out.println(e.getMessage());
}

    }
}
