package br.com.devstore.model;

public class Eletronico extends Produto {

    private int garantiaMeses;
    private String voltagem = "Nao informada";

    public Eletronico(int codigo, String nome, double precoBase,
                      int quantidadeEstoque, int garantiaMeses) {

        super(codigo, nome, precoBase, quantidadeEstoque);
        setGarantiaMeses(garantiaMeses);
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses) {
        if (garantiaMeses >= 0) {
            this.garantiaMeses = garantiaMeses;
        }
    }

    public String getVoltagem() {
        return voltagem;
    }

    public void setVoltagem(String voltagem) {
        this.voltagem = voltagem;
    }

    @Override
    public double calcularPrecoFinal() {
        return getPrecoBase() * 1.05;
    }
}