public class Main {
    public static void main(String[] args) {
        Cliente joao = new Cliente("João", "1234567", "joao@gmail.com");
        Conta contaJoao = new Conta("321", joao);
        contaJoao.depositar(1000f);
        contaJoao.consultarSaldo();
        contaJoao.sacar(300);
        contaJoao.sacar(1000);
        contaJoao.consultarSaldo();
    }
}
