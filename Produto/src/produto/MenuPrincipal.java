package produto;

import java.util.Scanner;

public class MenuPrincipal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== SISTEMA DE PRODUTOS - SOBRECARGA DE CONSTRUTORES ===");
        
        int opcao;
        do {
            System.out.println("\n📋 MENU PRINCIPAL:");
            System.out.println("1 - Criar produto apenas com nome");
            System.out.println("2 - Criar produto com nome e preço");
            System.out.println("3 - Criar produto completo");
            System.out.println("4 - Ver demonstração automática");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine();
            
            switch (opcao) {
                case 1:
                    System.out.print("\nDigite o nome do produto: ");
                    String nome1 = scanner.nextLine();
                    Produto produto1 = new Produto(nome1);
                    produto1.exibirInformacoes();
                    break;
                    
                case 2:
                    System.out.print("\nDigite o nome do produto: ");
                    String nome2 = scanner.nextLine();
                    System.out.print("Digite o preço: R$ ");
                    double preco2 = scanner.nextDouble();
                    scanner.nextLine();
                    Produto produto2 = new Produto(nome2, preco2);
                    produto2.exibirInformacoes();
                    break;
                    
                case 3:
                    System.out.print("\nDigite o nome do produto: ");
                    String nome3 = scanner.nextLine();
                    System.out.print("Digite o preço: R$ ");
                    double preco3 = scanner.nextDouble();
                    System.out.print("Digite a quantidade em estoque: ");
                    int estoque3 = scanner.nextInt();
                    scanner.nextLine();
                    Produto produto3 = new Produto(nome3, preco3, estoque3);
                    produto3.exibirInformacoes();
                    break;
                    
                case 4:
                    TesteProduto.main(null);
                    break;
                    
                case 0:
                    System.out.println("👋 Saindo do sistema...");
                    break;
                    
                default:
                    System.out.println("❌ Opção inválida!");
            }
            
        } while (opcao != 0);
        
        scanner.close();
    }
}