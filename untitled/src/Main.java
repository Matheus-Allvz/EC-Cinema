import Classes.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // 1. Configuração Inicial do Cinema
        System.out.println("--- Configurando o ambiente do cinema ---");

        // Criando um funcionário
        Funcionario joao = new Funcionario("João");

        // Criando um filme
        Filme filmeAventura = new Filme("As Crônicas de Java", 125);

        // Criando uma sala
        Sala sala3D = new Sala(5, 8, 10); // Sala 5, com 8 fileiras e 10 poltronas

        // Criando os lanches que o cinema vende
        Lanche pipoca = new Lanche("Pipoca Manteiga", "Pipoca grande com manteiga extra", 25.50f, 100);
        Lanche refrigerante = new Lanche("Refrigerante Cola", "Copo de 700ml", 12.00f, 200);
        System.out.println("Funcionário, Filme, Sala e Lanches criados.\n");


        // 2. Criação da Sessão
        System.out.println("--- Criando uma nova sessão ---");
        LocalDateTime horarioSessao = LocalDateTime.of(2025, 9, 3, 20, 30); // 03/Set/2025 às 20:30
        Sessao sessaoNoite = new Sessao(filmeAventura, sala3D, horarioSessao);
        System.out.println("Sessão para o filme '" + sessaoNoite.getFilme().getTitulo() + "' criada para as " + sessaoNoite.getHorario() + ".\n");


        // 3. Simulação da Chegada de um Cliente
        System.out.println("--- Um cliente chega para comprar ---");
        Cliente ana = new Cliente("Ana");
        System.out.println("Cliente: " + ana.getNome() + "\n");


        // 4. Processo de Venda
        System.out.println("--- Processando o pedido do cliente ---");

        // O funcionário João inicia um novo pedido para a cliente Ana
        Pedido pedidoAna = new Pedido(ana, joao);

        // A cliente escolhe os lanches que quer comprar
        List<Lanche> lanchesEscolhidos = new ArrayList<>();
        lanchesEscolhidos.add(pipoca);
        lanchesEscolhidos.add(refrigerante);

        // O pedido é finalizado com a venda do ingresso e dos lanches
        Ingresso ingressoComprado = pedidoAna.venderIngresso(sessaoNoite, "Inteira", lanchesEscolhidos);
        System.out.println("Venda finalizada!\n");


        // 5. Exibição do Resumo do Pedido
        System.out.println("=========================================");
        System.out.println("      RECIBO DO PEDIDO");
        System.out.println("=========================================");
        System.out.println("Cliente: " + pedidoAna.getCliente().getNome());
        System.out.println("Atendente: " + pedidoAna.getFuncionario().getNome());
        System.out.println("-----------------------------------------");
        System.out.println("Ingresso:");
        System.out.println("  Filme: " + ingressoComprado.getSessao().getFilme().getTitulo());
        System.out.println("  Sala: " + ingressoComprado.getSessao().getSala().getNumero());
        System.out.println("  Horário: " + ingressoComprado.getSessao().getHorario());
        System.out.println("  Tipo: " + ingressoComprado.getTipo());
        System.out.println("-----------------------------------------");
        System.out.println("Lanches Comprados:");

        float totalLanches = 0.0f;
        for (Lanche lanche : pedidoAna.getLanches()) {
            System.out.printf("  - %s (R$ %.2f)\n", lanche.getNome(), lanche.getValorUnitario());
            totalLanches += lanche.getValorUnitario();
        }
        System.out.println("-----------------------------------------");
        System.out.printf("Total Lanches: R$ %.2f\n", totalLanches);
        System.out.println("=========================================");

    }
}