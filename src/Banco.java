import java.util.ArrayList;
import java.util.List;

public class Banco {
    private String nome;
    private List<Conta> contas;

    public Banco(String nome) {
        this.nome = nome;
        this.contas = new ArrayList<>();
    }

    public void adicionarConta(Conta conta) {
        contas.add(conta);
    }

    public void listarContas() {
        for (Conta conta : contas) {
            System.out.println(conta.getTipo() + " - " + conta.getCliente().getNome() + " - Saldo: " + conta.getSaldo());
        }
    }
    public Conta getConta(int index) {
        if (index >= 0 && index < contas.size()) {
            return contas.get(index);
        }
        return null;
    }

    public boolean transferir(int origem, int destino, double valor) {
        Conta cOrigem = getConta(origem);
        Conta cDestino = getConta(destino);

        if (cOrigem != null && cDestino != null && cOrigem.sacar(valor)) {
            cDestino.depositar(valor);
            return true;
        }
        return false;
    }

}
