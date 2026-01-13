package service;

import modelo.Conversao;

public class ConversorService {
    private ApiService apiService;

    public ConversorService() {
        this.apiService = new ApiService();
    }

    public Conversao converter(String moedaOrigem, String moedaDestino, double valor)
            throws Exception {

        double taxa = apiService.getTaxaConversao(moedaOrigem, moedaDestino);
        double valorConvertido = valor * taxa;

        return new Conversao(moedaOrigem, moedaDestino, valor, valorConvertido, taxa);
    }
}