import java.util.List;

public class Banco {

    private String nome;
    private List<Cliente> contas;

    public Banco(String bancoDigital) {
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setContas(List<Cliente> contas) {
        this.contas = contas;
    }

    public void adicionarConta(Conta cc1) {
    }

    public void listarClientes() {
    }
}
