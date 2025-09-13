package br.edu.fatecpg.ativiadade_java.model;

public class Biblioteca {
    private String[] livros;          // Lista de livros cadastrados
    private int[] diasAtraso;         // Dias de atraso de cada livro (0 se não atrasado)
    private double[] multaPorDia;     // Multa cobrada por dia de atraso
    private boolean[] disponivel;     // Controle de disponibilidade (true = disponível)

    private int qtd;                  // Quantidade de livros cadastrados

    // Construtor
    public Biblioteca(int qtd) {
        this.qtd = qtd;
        livros = new String[qtd];
        diasAtraso = new int[qtd];
        multaPorDia = new double[qtd];
        disponivel = new boolean[qtd];

        // Inicializa tudo como disponível e sem atraso
        for (int i = 0; i < qtd; i++) {
            disponivel[i] = true;
            diasAtraso[i] = 0;
        }
    }

    // Método para cadastrar livros (nome e multa por dia)
    public void setLivro(int i, String nome, double multa) {
        if (i >= 1 && i <= qtd) {
            livros[i - 1] = nome;
            multaPorDia[i - 1] = multa;
            diasAtraso[i - 1] = 0;
            disponivel[i - 1] = true;
        }
    }

    // 1. Mostrar todos os livros com dias de atraso e multa por dia
    public void mostrarLivros() {
        System.out.println("\nLivros cadastrados:");
        for (int i = 0; i < qtd; i++) {
            System.out.println((i + 1) + ". " + livros[i] +
                " | Disponível: " + (disponivel[i] ? "Sim" : "Não") +
                " | Dias de atraso: " + diasAtraso[i] +
                " | Multa por dia: R$" + multaPorDia[i]);
        }
    }

    // 2. Calcular multa total acumulada de todos os livros atrasados
    public double multaTotal() {
        double total = 0;
        for (int i = 0; i < qtd; i++) {
            if (diasAtraso[i] > 0) {
                total += diasAtraso[i] * multaPorDia[i];
            }
        }
        return total;
    }

    // 3. Calcular média de dias de atraso dos livros devolvidos com atraso (>0)
    public double mediaDiasAtraso() {
        int soma = 0;
        int count = 0;
        for (int i = 0; i < qtd; i++) {
            if (diasAtraso[i] > 0) {
                soma += diasAtraso[i];
                count++;
            }
        }
        if (count == 0) return 0;
        return (double) soma / count;
    }

    // 4. Emprestar um livro (remover temporariamente da lista de disponíveis)
    public String emprestarLivro(int i) {
        if (i >= 1 && i <= qtd) {
            if (disponivel[i - 1]) {
                disponivel[i - 1] = false;
                diasAtraso[i - 1] = 0;  // reseta atraso ao emprestar
                return "Livro '" + livros[i - 1] + "' emprestado com sucesso!";
            } else {
                return "Livro já está emprestado.";
            }
        }
        return "Número do livro inválido.";
    }

    // 5. Devolver um livro informando os dias de atraso e atualizando multa
    public String devolverLivro(int i, int atraso) {
        if (i >= 1 && i <= qtd) {
            if (!disponivel[i - 1]) {
                disponivel[i - 1] = true;
                diasAtraso[i - 1] = atraso;
                return "Livro '" + livros[i - 1] + "' devolvido com " + atraso + " dia(s) de atraso.";
            } else {
                return "Este livro não estava emprestado.";
            }
        }
        return "Número do livro inválido.";
    }
}


