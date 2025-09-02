package Classes;

import java.util.List;
import java.util.ArrayList;

public class Pedido {

    private Cliente cliente;
    private Funcionario funcionario;
    private List<Lanche> lanches;
    private Ingresso ingresso;

    public Pedido(Cliente cliente, Funcionario funcionario) {
        this.cliente = cliente;
        this.funcionario = funcionario;
        this.lanches = new ArrayList<>(); // A lista de lanches começa vazia.
    }


    public Ingresso venderIngresso(Sessao sessao, String tipo, List<Lanche> lanchesComprados) {
        // 1. Cria o Ingresso, que agora pertence a este Pedido (Composição).
        this.ingresso = new Ingresso(sessao, tipo, 1);

        // 2. Adiciona os lanches ao pedido (Agregação).
        if (lanchesComprados != null) {
            this.lanches.addAll(lanchesComprados);
        }

        return this.ingresso;
    }


    // --- Getters e Setters ---

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }

    public List<Lanche> getLanches() {
        return lanches;
    }

    public void setLanches(List<Lanche> lanches) {
        this.lanches = lanches;
    }

    public Ingresso getIngresso() {
        return ingresso;
    }

    public void setIngresso(Ingresso ingresso) {
        this.ingresso = ingresso;
    }
}