package ui;

import service.ConversorService;
import modelo.Conversao;
import java.util.Scanner;

public class Menu {
    private Scanner scanner;
    private ConversorService conversorService;

    public Menu() {
        this.scanner = new Scanner(System.in);
        this.conversorService = new ConversorService();
    }

    public void exibir() {
        System.out.println("*****************************************");
        System.out.println("   SEJA BEM-VINDO AO CONVERSOR DE MOEDAS");
        System.out.println("*****************************************");

        while (true) {
            exibirMenuPrincipal();
            int opcao = lerOpcao();

            switch (opcao) {
                case 1:
                    realizarConversao();
                    break;
                case 2:
                    exibirMoedasPopulares();
                    break;
                case 3:
                    System.out.println("\nObrigado por nos escolher para te ajudar!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }
    }

    private void exibirMenuPrincipal() {
        System.out.println("\n=== MENU PRINCIPAL ===");
        System.out.println("1. Converter moeda");
        System.out.println("2. Ver moedas populares");
        System.out.println("3. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private int lerOpcao() {
        while (!scanner.hasNextInt()) {
            System.out.print("Por favor, digite um número: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    private void realizarConversao() {
        System.out.println("\n=== CONVERSÃO DE MOEDAS ===");

        System.out.print("Moeda de origem (ex: BRL, USD, EUR): ");
        String origem = scanner.next().toUpperCase();

        System.out.print("Moeda de destino (ex: USD, EUR, GBP): ");
        String destino = scanner.next().toUpperCase();

        System.out.print("Valor a converter: ");
        double valor = scanner.nextDouble();

        try {
            Conversao resultado = conversorService.converter(origem, destino, valor);

            System.out.println("\nCONVERSÃO REALIZADA COM SUCESSO!");
            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
            System.out.println(resultado);
            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        } catch (Exception e) {
            System.out.println("\nERRO: " + e.getMessage());
            System.out.println("Verifique os códigos das moedas e tente novamente.");
        }
    }

    private void exibirMoedasPopulares() {
        System.out.println("\n=== MOEDAS POPULARES ===");
        System.out.println("USD - Dólar Americano ($)");
        System.out.println("EUR - Euro (€)");
        System.out.println("GBP - Libra Esterlina (£)");
        System.out.println("JPY - Iene Japonês (¥)");
        System.out.println("BRL - Real Brasileiro (R$)");
        System.out.println("CAD - Dólar Canadense (C$)");
        System.out.println("AUD - Dólar Australiano (A$)");
        System.out.println("CHF - Franco Suíço (CHF)");
        System.out.println("CNY - Yuan Chinês (¥)");
        System.out.println("INR - Rúpia Indiana (₹)");
    }
}