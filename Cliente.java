public class Cliente extends Pessoa {
    private Conta conta;

    public Cliente(String nome, String cpf, Conta conta) {
        super(nome, cpf);
        this.conta = conta;
    }

    public Conta getConta() {
        return conta;
    }
}
