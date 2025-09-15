import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Banco banco = new Banco("Banco XPTO");

        int opcao;
        do {
            System.out.println("\n=== MENU BANCO ===");
            System.out.println("1 - Criar Conta Corrente");
            System.out.println("2 - Criar Conta Poupança");
            System.out.println("3 - Depositar");
            System.out.println("4 - Sacar");
            System.out.println("5 - Transferir");
            System.out.println("6 - Listar Contas");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Nome do cliente: ");
                    sc.nextLine(); // consumir quebra de linha
                    String nome1 = sc.nextLine();
                    System.out.print("CPF: ");
                    String cpf1 = sc.nextLine();
                    Cliente c1 = new Cliente(nome1, cpf1);
                    Conta cc = new ContaCorrente(c1);
                    banco.adicionarConta(cc);
                    System.out.println("Conta Corrente criada!");
                    break;

                case 2:
                    System.out.print("Nome do cliente: ");
                    sc.nextLine();
                    String nome2 = sc.nextLine();
                    System.out.print("CPF: ");
                    String cpf2 = sc.nextLine();
                    Cliente c2 = new Cliente(nome2, cpf2);
                    Conta cp = new ContaPoupanca(c2);
                    banco.adicionarConta(cp);
                    System.out.println("Conta Poupança criada!");
                    break;

                case 3:
                    System.out.print("Índice da conta para depósito: ");
                    int iDep = sc.nextInt();
                    System.out.print("Valor: ");
                    double vDep = sc.nextDouble();
                    banco.getConta(iDep).depositar(vDep);
                    System.out.println("Depósito realizado!");
                    break;

                case 4:
                    System.out.print("Índice da conta para saque: ");
                    int iSaq = sc.nextInt();
                    System.out.print("Valor: ");
                    double vSaq = sc.nextDouble();
                    if (banco.getConta(iSaq).sacar(vSaq)) {
                        System.out.println("Saque realizado!");
                    } else {
                        System.out.println("Saldo insuficiente!");
                    }
                    break;

                case 5:
                    System.out.print("Conta origem: ");
                    int origem = sc.nextInt();
                    System.out.print("Conta destino: ");
                    int destino = sc.nextInt();
                    System.out.print("Valor: ");
                    double valor = sc.nextDouble();
                    if (banco.transferir(origem, destino, valor)) {
                        System.out.println("Transferência realizada!");
                    } else {
                        System.out.println("Erro na transferência.");
                    }
                    break;

                case 6:
                    banco.listarContas();
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}
