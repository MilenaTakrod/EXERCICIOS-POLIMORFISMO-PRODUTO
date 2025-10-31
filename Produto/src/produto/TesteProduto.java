package produto;

import java.util.Scanner;

public class TesteProduto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== TESTE DE PRODUTO - SOBRECARGA DE CONSTRUTORES ===");
        
        System.out.println("\n🧪 TESTANDO OS TRÊS CONSTRUTORES:");
        
        System.out.println("\n1. Construtor com apenas nome:");
        Produto produto1 = new Produto("Caderno");
        produto1.exibirInformacoes();
        
        System.out.println("\n2. Construtor com nome e preço:");
        Produto produto2 = new Produto("Caneta", 2.50);
        produto2.exibirInformacoes();
        
        System.out.println("\n3. Construtor completo:");
        Produto produto3 = new Produto("Mochila", 89.90, 15);
        produto3.exibirInformacoes();
        
        System.out.println("\n=== FIM DO TESTE AUTOMÁTICO ===");
        
        scanner.close();
    }
}