// Main.java
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static List<String> lista = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        
        System.out.println("--- Gerenciador de Lista em Memória ---");
        
        do {
            exibirMenu();
            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine(); // Consome a quebra de linha
                
                switch (opcao) {
                    case 1:
                        adicionarItem();
                        break;
                    case 2:
                        listarItens();
                        break;
                    case 3:
                        removerItem();
                        break;
                    case 4:
                        System.out.println("Saindo do programa. Tchau!");
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } else {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                scanner.next(); // Limpa a entrada inválida
                opcao = 0; // Define uma opção que não é 4 para continuar o loop
            }
        } while (opcao != 4);
    }

    private static void exibirMenu() {
        System.out.println("\n-------------------------");
        System.out.println("Escolha uma opção:");
        System.out.println("1. Adicionar item à lista");
        System.out.println("2. Listar itens existentes");
        System.out.println("3. Remover item pelo índice");
        System.out.println("4. Sair do menu");
        System.out.print("Sua escolha: ");
    }

    private static void adicionarItem() {
        System.out.print("Digite o item a ser adicionado: ");
        String item = scanner.nextLine();
        lista.add(item);
        System.out.println("Item '" + item + "' adicionado com sucesso!");
    }

    private static void listarItens() {
        if (lista.isEmpty()) {
            System.out.println("A lista está vazia.");
            return;
        }
        System.out.println("\n--- ITENS DA LISTA ---");
        for (int i = 0; i < lista.size(); i++) {
            System.out.println("[" + i + "] " + lista.get(i));
        }
        System.out.println("----------------------");
    }

    private static void removerItem() {
        if (lista.isEmpty()) {
            System.out.println("A lista está vazia. Nada a remover.");
            return;
        }

        listarItens();
        System.out.print("Digite o índice do item a ser removido: ");
        
        if (scanner.hasNextInt()) {
            int indice = scanner.nextInt();
            scanner.nextLine(); // Consome a quebra de linha

            if (indice >= 0 && indice < lista.size()) {
                String itemRemovido = lista.remove(indice);
                System.out.println("Item '" + itemRemovido + "' no índice [" + indice + "] removido com sucesso!");
            } else {
                System.out.println("Índice inválido.");
            }
        } else {
            System.out.println("Entrada inválida. O índice deve ser um número.");
            scanner.nextLine(); // Limpa a entrada inválida
        }
    }
}