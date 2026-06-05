import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Doador {
    private String nome;
    private String contato;

    public Doador(String nome, String contato) {
        this.nome = nome;
        this.contato = contato;
    }

    public String getNome() {
        return nome;
    }

    public String getContato() {
        return contato;
    }
}

class Doacao {
    private String tipo;
    private double valor;
    private String descricaoItem;
    private Doador doador;

    public Doacao(Doador doador, double valor) {
        this.doador = doador;
        this.tipo = "Dinheiro";
        this.valor = valor;
        this.descricaoItem = "N/A";
    }

    public Doacao(Doador doador, String descricaoItem) {
        this.doador = doador;
        this.tipo = "Item";
        this.valor = 0.0;
        this.descricaoItem = descricaoItem;
    }

    public void exibirDados() {
        System.out.println(
            "Doador: " + doador.getNome() +
            " | Tipo: " + tipo +
            " | Valor: R$" + valor +
            " | Descrição: " + descricaoItem
        );
    }

    public double getValor() {
        return valor;
    }
}

public class SistemaDoacoes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Doacao> listaDoacoes = new ArrayList<>();
        int opcao = 0;

        System.out.println("=== SISTEMA DE GESTÃO DE DOAÇÕES ===");

        while (opcao != 4) {
            System.out.println("\n1. Registrar Doação em Dinheiro");
            System.out.println("2. Registrar Doação de Item");
            System.out.println("3. Emitir Relatório");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            if (!sc.hasNextInt()) {
                System.out.println("Digite um número válido!");
                sc.nextLine();
                continue;
            }

            opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1 || opcao == 2) {

                System.out.print("Nome do doador: ");
                String nome = sc.nextLine();

                System.out.print("Contato do doador: ");
                String contato = sc.nextLine();

                Doador doador = new Doador(nome, contato);

                if (opcao == 1) {

                    System.out.print("Valor da doação: R$ ");

                    if (!sc.hasNextDouble()) {
                        System.out.println("Valor inválido!");
                        sc.nextLine();
                        continue;
                    }

                    double valor = sc.nextDouble();
                    sc.nextLine();

                    if (valor <= 0) {
                        System.out.println("O valor deve ser maior que zero!");
                        continue;
                    }

                    listaDoacoes.add(new Doacao(doador, valor));
                    System.out.println("Doação registrada com sucesso!");

                } else {

                    System.out.print("Descrição do item: ");
                    String item = sc.nextLine();

                    if (item.trim().isEmpty()) {
                        System.out.println("A descrição não pode estar vazia!");
                        continue;
                    }

                    listaDoacoes.add(new Doacao(doador, item));
                    System.out.println("Doação registrada com sucesso!");
                }

            } else if (opcao == 3) {

                System.out.println("\n--- RELATÓRIO DE DOAÇÕES ---");

                double totalDinheiro = 0;

                if (listaDoacoes.isEmpty()) {
                    System.out.println("Nenhuma doação registrada.");
                } else {
                    for (Doacao d : listaDoacoes) {
                        d.exibirDados();
                        totalDinheiro += d.getValor();
                    }

                    System.out.printf("Total arrecadado em dinheiro: R$ %.2f%n", totalDinheiro);
                }

            } else if (opcao == 4) {

                System.out.println("Sistema encerrado.");

            } else {

                System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }
}
