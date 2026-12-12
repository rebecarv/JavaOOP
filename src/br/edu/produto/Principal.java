package br.edu.produto;

public class Principal {
    public static void main(String[] args) {
        // Produto criado com o construtor padrão; nome e preço definidos pelos setters
        Produto produto1 = new Produto();
        produto1.setNome("Lápis");
        produto1.setPreco(2.50);

        // Produtos criados com o construtor com parâmetros
        Produto produto2 = new Produto("Caderno", 19.90);
        Produto produto3 = new Produto("Caneta", 3.50);

        produto1.exibirDados();
        produto2.exibirDados();
        produto3.exibirDados();

        Produto.exibirQuantidadeTotal();
    }
}