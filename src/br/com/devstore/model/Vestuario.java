package br.com.devstore.model;

public class Vestuario extends Produto implements Promocional {

    private String tamanho;
    private String cor;
    private String material = "Nao informado";
    private double descontoPercentual;

    public Vestuario(int codigo, String nome, double precoBase,
                     int quantidadeEstoque, String tamanho, String cor) {

        super(codigo, nome, precoBase, quantidadeEstoque);

        this.tamanho = tamanho;
        this.cor = cor;
        this.descontoPercentual = 0;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public double getDescontoPercentual() {
        return descontoPercentual;
    }

    @Override
    public void aplicarCupomDesconto(double percentual) {
        if (percentual >= 0 && percentual <= 50) {
            descontoPercentual = percentual;
        }
    }

    @Override
    public double calcularPrecoFinal() {

        if (descontoPercentual > 0) {
            return getPrecoBase() * (1 - descontoPercentual / 100);
        }

        if (getQuantidadeEstoque() > 20) {
            return getPrecoBase() * 0.90;
        }

        return getPrecoBase();
    }
}
    
    