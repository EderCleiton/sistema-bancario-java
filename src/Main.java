public class Main {
    public static void main(String[] args) {
        //CRIAR CLIENTES
        Cliente maria = new Cliente("Maria", "11000332", "maria@gmail.com");
        Cliente alex = new Cliente("Alex", "2031124", "alex@gmail.com");

        //VINCULAR O CLIENTE A UMA CONTA
        Conta conta1 = new Conta("001", maria);
        Conta conta2 = new Conta("002", alex);


        BancoService banco = new BancoService();
        banco.adicionarConta(conta1);
        banco.adicionarConta(conta2);


        banco.listarContas();

        banco.removerConta("002");

        banco.listarContas();

    }
}
