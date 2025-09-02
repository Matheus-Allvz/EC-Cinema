package Classes;

public class Cliente {

    private String nome;

    public Cliente(String nome) {
        this.nome = nome;
    }

    public Ingresso comprarIngresso(Sessao sessao, String tipo) {
        Ingresso novoIngresso = new Ingresso(sessao, tipo, 1);
        return novoIngresso;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
