public class Conta {
    private String numeroConta;
    private Cliente titular;
    private double saldo;

    public Conta(String numeroConta, Cliente titular) {
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.saldo = 0.0;
    }

    public String getNumeroConta() {
        return numeroConta;
    }

    public Cliente getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public double depositar(double valor) {
        if (valor > 0) {
            saldo = saldo + valor;
        } else {
            System.out.println("Não é possivel depositar!");
        }
        return saldo;
    }

    public double sacar(double valor) {
        if (valor > 0 && saldo >= valor) {
            saldo = saldo - valor;
        } else {
            System.out.println("Não foi possivel sacar!");
        }
        return saldo;
    }

    public void consultarSaldo() {
        System.out.println("Seu saldo atual é " + saldo);
    }
}
