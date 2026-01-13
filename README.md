# 💱 Conversor de Moedas em Java

![Java](https://img.shields.io/badge/Java-25-orange)
![GitHub](https://img.shields.io/badge/GitHub-Repository-blue)
![License](https://img.shields.io/badge/License-MIT-green)

Projeto desenvolvido como parte do programa **Oracle ONE + Alura**, um conversor de moedas que utiliza API em tempo real para obter taxas de câmbio atualizadas.

## ✨ Funcionalidades

- ✅ Conversão entre múltiplas moedas (USD, BRL, EUR, GBP, JPY, etc.)
- ✅ Taxas de câmbio em tempo real via API
- ✅ Interface intuitiva no terminal
- ✅ Tratamento de erros e validações
- ✅ Histórico de conversões
- ✅ Código modular e organizado

## 🏗️ Arquitetura do Projeto
````
conversormoedas/
└── src/
├── Principal.java # Ponto de entrada
├── Menu.java # Interface do usuário
├── ApiService.java # Comunicação com API externa
├── ConversorService.java # Lógica de conversão
├── Moeda.java # Modelo de dados
└── Conversao.java # Resultado da conversão
````

## 🚀 Como Executar

### Pré-requisitos
- **Java JDK 25** ou superior
- Conexão com internet (para acesso à API)
- Chave API gratuita do [ExchangeRate-API](https://www.exchangerate-api.com/)

### Passos
1. Clone o repositório:

```bash
git clone https://github.com/gioticianelli/conversormoedas.git
cd conversormoedas
```
2. Compile o projeto:
```bash
cd src
javac Principal.java
```
3.Execute:
```bash
java Principal
```
4.Siga as instruções no menu interativo!

# Como Usar
1. Execute o programa
2. Escolha a opção de conversão
3. Digite o código da moeda de origem (ex: BRL)
4. Digite o código da moeda de destino (ex: USD)
5. Informe o valor a ser convertido
6. Veja o resultado instantaneamente!


## Configuração da API

1. Registre-se gratuitamente em [ExchangeRate-API](https://www.exchangerate-api.com/)
2. Obtenha sua chave API
3. No código, substitua no arquivo `ApiService.java`:

```java
private static final String API_KEY = "SUA_CHAVE_AQUI";
```

## Moedas Suportadas

| Código | Moeda | Símbolo |
|--------|-------|---------|
| USD | Dólar Americano | $ |
| BRL | Real Brasileiro | R$ |
| EUR | Euro | € |
| GBP | Libra Esterlina | £ |
| JPY | Iene Japonês | ¥ |
| CAD | Dólar Canadense | C$ |
| AUD | Dólar Australiano | A$ |

*Suporta todas as moedas disponíveis na API*

## Tecnologias Utilizadas

- **Java 25** - Linguagem principal
- **HTTP Client API** - Comunicação com API REST
- **ExchangeRate-API** - Fonte de dados de câmbio
- **Git** - Controle de versão
- **GitHub** - Hospedagem do código


## Autor

**Giovanna Ticianelli**  
[GitHub](https://github.com/gioticianelli)  
Estudante do programa Oracle ONE + Alura

## Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.
