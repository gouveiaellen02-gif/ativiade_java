package br.edu.fatecpg.ativiadade_java.model;

public class Videolocadora {
	
	
	    private String[] filmes;
	    private int[] vezesAlugado;
	    private double[] precosLocacao;
	    private int qtd;

	    public Videolocadora(int qtd) {
	        this.qtd = qtd;
	        filmes = new String[qtd];
	        vezesAlugado = new int[qtd];
	        precosLocacao = new double[qtd];
	    }

	    public void setFilme(int i, String nome, double preco) {
	        if (i >= 1 && i <= qtd) {
	            filmes[i - 1] = nome;
	            precosLocacao[i - 1] = preco;
	            vezesAlugado[i - 1] = 0;
	        }
	    }

	    public void listarFilmes() {
	        System.out.println("\n--- Filmes ---");
	        for (int i = 0; i < qtd; i++) {
	            System.out.println((i + 1) + " - " + filmes[i] +
	                    " | Preço: R$" + precosLocacao[i] +
	                    " | Alugado: " + vezesAlugado[i] + "x");
	        }
	    }

	    public String alugarFilme(int i) {
	        if (i >= 1 && i <= qtd) {
	            vezesAlugado[i - 1]++;
	            return "Filme alugado: " + filmes[i - 1];
	        }
	        return "Filme inválido!";
	    }

	    public String devolverFilme(int i) {
	        if (i >= 1 && i <= qtd) {
	            return "Filme devolvido: " + filmes[i - 1];
	        }
	        return "Filme inválido!";
	    }

	    public double faturamentoEsperado() {
	        double total = 0;
	        for (double preco : precosLocacao) {
	            total += preco;
	        }
	        return total;
	    }

	    public String filmeMaisAlugado() {
	        int max = 0;
	        int pos = 0;
	        for (int i = 0; i < qtd; i++) {
	            if (vezesAlugado[i] > max) {
	                max = vezesAlugado[i];
	                pos = i;
	            }
	        }
	        return "Mais alugado: " + filmes[pos] + " (" + max + "x)";
	    }
	}

	


