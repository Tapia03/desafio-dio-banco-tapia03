public class Main {
    public static void main(String[] args) {

        Banco banco = new Banco("Banco Digital");

        Cliente cliente1 = new Cliente("Rodrigo");
        Conta cc = new ContaCorrente(cliente1);
        cc.depositar(500);
        cc.imprimirExtrato();

        Cliente cliente2 = new Cliente("Brenda");
        Conta cp1 = new ContaPoupanca(cliente2);
        cp1.depositar(800);
        cp1.imprimirExtrato();


        banco.listarClientes();
    }

}
