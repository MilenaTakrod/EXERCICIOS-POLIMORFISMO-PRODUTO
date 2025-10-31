package produto;

public class Produto {
    private String nome;
    private double preco;
    private int quantidadeEstoque;

    public Produto(String nome) {
        this.nome = nome;
        this.preco = 0.0;
        this.quantidadeEstoque = 0;
        System.out.println("✅ Produto criado: " + nome + " (sem preço e estoque)");
    }

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEstoque = 0;
        System.out.println("✅ Produto criado: " + nome + " - R$ " + preco + " (sem estoque)");
    }

    public Produto(String nome, double preco, int quantidadeEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
        System.out.println("✅ Produto criado: " + nome + " - R$ " + preco + " - Estoque: " + quantidadeEstoque + " unidades");
    }

    public void exibirInformacoes() {
        System.out.println("\n📦 INFORMAÇÕES DO PRODUTO:");
        System.out.println("   Nome: " + nome);
        System.out.println("   Preço: R$ " + preco);
        System.out.println("   Estoque: " + quantidadeEstoque + " unidades");
        System.out.println("   Valor total em estoque: R$ " + (preco * quantidadeEstoque));
    }

    public String getNome() {
        return nome;
    }
    
    public double getPreco() {
        return preco;
    }
    
    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }
}