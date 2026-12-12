package br.edu.produto;

public class Produto {
    private String nome;
    private double preco;
    private static int quantidadeTotal = 0;

    // Construtor padrão: apenas incrementa o contador
    public Produto() {
        quantidadeTotal++;
    }

    // Construtor com parâmetros (sobrecarga): define nome e preço e incrementa o contador
    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
        quantidadeTotal++;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void exibirDados() {
        System.out.printf("Produto: %s | Preço: R$ %.2f%n", nome, preco);
    }

    public static void exibirQuantidadeTotal() {
        System.out.println("Quantidade total de produtos cadastrados: " + quantidadeTotal);
    }
}