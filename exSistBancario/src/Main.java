
public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco("Banco XPTO");

        Cliente cliente1 = new Cliente("Ana", "111.111.111-11");
        Cliente cliente2 = new Cliente("João", "222.222.222-22");

        Conta conta1 = new ContaCorrente(cliente1);
        Conta conta2 = new ContaPoupanca(cliente2);

        conta1.depositar(500);
        conta2.depositar(1000);
        conta2.sacar(200);

        banco.adicionarConta(conta1);
        banco.adicionarConta(conta2);

        banco.listarContas();
    }
}
