import java.util.ArrayList;

public class BancoService {
    private ArrayList<Conta> contas;

    // CONSTRUTOR
    public BancoService() {
        this.contas = new ArrayList<>();
    }

    // ADICIONAR CONTA
    public void adicionarConta(Conta conta) {
        for (Conta c : contas) {
            if (c.getNumeroConta().equals(conta.getNumeroConta())) {
                System.out.println("Essa conta já existe!!");
                return;
            }
        }
        contas.add(conta);
        System.out.println("Conta cadastrada!!");
    }

    public void listarContas() {
        for (Conta conta : contas) {
            System.out.println("Numero Conta: " + conta.getNumeroConta());
            System.out.println("Titular : " + conta.getTitular().getNome());
            System.out.println("Saldo: " + conta.getSaldo());
            System.out.println("-");
        }

    }

    public void removerConta(String numero){
    Conta conta = buscarConta(numero);

    if(conta != null){
        contas.remove(conta);
        System.out.println("A conta foi removida!!");
    } else {
        System.out.println("Conta não encontrada!");
    }
    }

    public Conta buscarConta(String numero) {
        for (Conta a : contas) {
            if (a.getNumeroConta().equals(numero)) {
                return a;
            }
        }
        return null;
    }
}
