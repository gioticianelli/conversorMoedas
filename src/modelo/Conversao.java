package modelo;

public class Conversao {
    private String moedaOrigem;
    private String moedaDestino;
    private double valorOriginal;
    private double valorConvertido;
    private double taxaConversao;

    public Conversao(String moedaOrigem, String moedaDestino,
                     double valorOriginal, double valorConvertido,
                     double taxaConversao) {
        this.moedaOrigem = moedaOrigem;
        this.moedaDestino = moedaDestino;
        this.valorOriginal = valorOriginal;
        this.valorConvertido = valorConvertido;
        this.taxaConversao = taxaConversao;
    }

    // Getters
    public String getMoedaOrigem() { return moedaOrigem; }
    public String getMoedaDestino() { return moedaDestino; }
    public double getValorOriginal() { return valorOriginal; }
    public double getValorConvertido() { return valorConvertido; }
    public double getTaxaConversao() { return taxaConversao; }

    @Override
    public String toString() {
        return String.format("%.2f %s = %.2f %s (Taxa: 1 %s = %.4f %s)",
                valorOriginal, moedaOrigem,
                valorConvertido, moedaDestino,
                moedaOrigem, taxaConversao, moedaDestino);
    }
}