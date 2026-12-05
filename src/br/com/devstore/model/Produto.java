package br.com.devstore.model;

public abstract class Produto implements Vendavel {
    private int codigo;
    private String nome;
    private double precoBase; 
    private int quantidadeEstoque;

    public Produto (int codigo, String nome, double precoBase, int quantidadeEstoque) {
        this.codigo = codigo; 
        this.nome = nome; 
        setPrecoBase(precoBase); 
        setQuantidadeEstoque(quantidadeEstoque);
    }
    public int getCodigo() {
        return codigo; 
    }

    public String getNome() {
        return nome;
    }

    public double getPrecoBase() { 
        return precoBase; 
    }
    
    public int getQuantidadeEstoque() {
        return quantidadeEstoque; 
    }

    public void setNome(String nome) {
        this.nome = nome; 
    }

    public void setPrecoBase(double precoBase) {
        if (precoBase >= 0) {
            this.precoBase = precoBase;
        }
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        if (quantidadeEstoque >= 0) {
            this.quantidadeEstoque = quantidadeEstoque;
        }
    }

    public abstract double calcularPrecoFinal();
    
    @Override
    public void gerarNotaFiscal() {
    System.out.println("Nota fiscal - DevStore");
    System.out.println("Produto: " + nome);
    System.out.println("Codigo: " + codigo);
    System.out.println("Valor: R$ " + calcularPrecoFinal());

}
}
