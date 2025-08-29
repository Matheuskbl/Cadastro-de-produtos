 import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Produto {
    private int codigo;
    private String nome;
    private float preco;

    public Produto(int codigo, String nome, float preco) {
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
    }

  
    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public float getPreco() {
        return preco;
    }

    public void setPreco(float preco) {
        this.preco = preco;
    }

    @Override
    public String toString() {
        return String.format("Código: %d | Nome: %s | Preço: R$ %.2f", codigo, nome, preco);
    }
}

public class CatalogoProdutos {
    private List<Produto> produtos;
    private Scanner scanner;

    public CatalogoProdutos() {
        produtos = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    public void executar() {
        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");
            
            switch (opcao) {
                case 1:
                    inserirProduto();
                    break;
                case 2:
                    buscarProduto();
                    break;
                case 3:
                    atualizarPreco();
                    break;
                case 4:
                    listarProdutos();
                    break;
                case 5:
                    contarProdutos();
                    break;
                case 0:
                    System.out.println("Saindo do programa...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
            System.out.println();
        } while (opcao != 0);
        
        scanner.close();
    }

    private void exibirMenu() {
        System.out.println("=== CATÁLOGO DE PRODUTOS ===");
        System.out.println("1. Inserir produto em posição");
        System.out.println("2. Buscar produto por código");
        System.out.println("3. Atualizar preço de produto");
        System.out.println("4. Listar produtos");
        System.out.println("5. Contar produtos");
        System.out.println("0. Sair");
    }

    private void inserirProduto() {
        System.out.println("\n--- INSERIR PRODUTO ---");
        
        int codigo = lerInteiro("Digite código: ");
        
    
        if (buscarProdutoPorCodigo(codigo) != null) {
            System.out.println("Erro: Já existe um produto com este código!");
            return;
        }
        
        System.out.print("Digite nome: ");
        String nome = scanner.nextLine();
        
        float preco = lerFloat("Digite preço: ");
        int posicao = lerInteiro("Digite posição: ");
        
       
        if (posicao < 0 || posicao > produtos.size()) {
            System.out.println("Posição inválida! Deve estar entre 0 e " + produtos.size());
            return;
        }
        
        Produto novoProduto = new Produto(codigo, nome, preco);
        produtos.add(posicao, novoProduto);
        System.out.println("Produto inserido com sucesso!");
    }

    private void buscarProduto() {
        System.out.println("\n--- BUSCAR PRODUTO ---");
        int codigo = lerInteiro("Digite o código do produto: ");
        
        Produto produto = buscarProdutoPorCodigo(codigo);
        if (produto != null) {
            System.out.println("Produto encontrado:");
            System.out.println(produto);
        } else {
            System.out.println("Produto não encontrado!");
        }
    }

    private void atualizarPreco() {
        System.out.println("\n--- ATUALIZAR PREÇO ---");
        int codigo = lerInteiro("Digite o código do produto: ");
        
        Produto produto = buscarProdutoPorCodigo(codigo);
        if (produto != null) {
            float novoPreco = lerFloat("Digite o novo preço: ");
            produto.setPreco(novoPreco);
            System.out.println("Preço atualizado com sucesso!");
        } else {
            System.out.println("Produto não encontrado!");
        }
    }

    private void listarProdutos() {
        System.out.println("\n--- LISTA DE PRODUTOS ---");
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
        } else {
            for (int i = 0; i < produtos.size(); i++) {
                System.out.println((i + 1) + ". " + produtos.get(i));
            }
        }
    }

    private void contarProdutos() {
        System.out.println("\n--- QUANTIDADE DE PRODUTOS ---");
        System.out.println("Total de produtos cadastrados: " + produtos.size());
    }

    private Produto buscarProdutoPorCodigo(int codigo) {
        for (Produto produto : produtos) {
            if (produto.getCodigo() == codigo) {
                return produto;
            }
        }
        return null;
    }

    
    private int lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número inteiro válido!");
            }
        }
    }

    private float lerFloat(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Float.parseFloat(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número decimal válido!");
            }
        }
    }

    public static void main(String[] args) {
        CatalogoProdutos catalogo = new CatalogoProdutos();
        catalogo.executar();
    }
}