package br.edu.fatecpg.ativiadade_java.model;

public class Loja {
    private String[] nomesProdutos;
    private int[] quantidadeEstoque;
    private double[] precosProdutos;
    private int qtd;

    // Construtor
    public Loja(int qtd) {
        this.qtd = qtd;
        nomesProdutos = new String[qtd];
        quantidadeEstoque = new int[qtd];
        precosProdutos = new double[qtd];
    }

    // Cadastrar produto
    public void setProduto(int i, String nome, double preco, int qtdEstoque) {
        if (i >= 1 && i <= qtd) {
            nomesProdutos[i - 1] = nome;
            precosProdutos[i - 1] = preco;
            quantidadeEstoque[i - 1] = qtdEstoque;
        }
    }

    // Mostrar produtos cadastrados
    public void getProdutos() {
        System.out.println("\nProdutos cadastrados:");
        for (int i = 0; i < qtd; i++) {
            System.out.println((i + 1) + ". " + nomesProdutos[i] +
                    " | Preço: R$" + precosProdutos[i] +
                    " | Estoque: " + quantidadeEstoque[i]);
        }
    }

    // Mostrar maior e menor preço de produtos
    public String produtosDestaque() {
        double precoMenor = Double.MAX_VALUE;
        double precoMaior = 0;
        for (int i = 0; i < qtd; i++) {
            if (precosProdutos[i] > precoMaior) {
                precoMaior = precosProdutos[i];
            }
            if (precosProdutos[i] < precoMenor) {
                precoMenor = precosProdutos[i];
            }
        }
        return "O Maior Preço de Produto é: R$" + precoMaior + "\n" +
                "O Menor Preço de Produto é: R$" + precoMenor;
    }

    // Valor total do estoque
    public double valorTotalEstoque() {
        double valorTotal = 0;
        for (int i = 0; i < qtd; i++) {
            valorTotal += precosProdutos[i] * quantidadeEstoque[i];
        }
        return valorTotal;
    }

    // Comprar produto (reduzir estoque)
    public String comprarProduto(int i, int qtdComprar) {
        if (i >= 1 && i <= qtd) {
            if (quantidadeEstoque[i - 1] >= qtdComprar) {
                quantidadeEstoque[i - 1] -= qtdComprar;
                return "Compra realizada! Obrigado pela preferência.";
            } else {
                return "Estoque insuficiente para essa compra.";
            }
        }
        return "Produto inválido.";
    }

    // Repor produto (aumentar estoque)
    public String reporProduto(int i, int qtdRepor) {
        if (i >= 1 && i <= qtd) {
            quantidadeEstoque[i - 1] += qtdRepor;
            return "Estoque atualizado com sucesso!";
        }
        return "Produto inválido.";
    }
}


