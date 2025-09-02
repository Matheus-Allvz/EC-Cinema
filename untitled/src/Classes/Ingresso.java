package Classes;

public class Ingresso {

    private String tipo;
    private int quantidade;
    private Sessao sessao;

    public Ingresso(Sessao sessao, String tipo, int quantidade) {
        this.sessao = sessao;
        this.tipo = tipo;
        this.quantidade = quantidade;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public Sessao getSessao() {
        return sessao;
    }

    public void setSessao(Sessao sessao) {
        this.sessao = sessao;
    }
}
