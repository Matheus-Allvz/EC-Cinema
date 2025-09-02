package Classes;

public class Sala {

    private int numero;
    private char[][] poltronas;
    private int capacidade;

    public Sala(int numero, int fileiras, int assentosPorFileira) {
        this.numero = numero;
        this.poltronas = new char[fileiras][assentosPorFileira];
        this.capacidade = fileiras * assentosPorFileira;

        for (int i = 0; i < fileiras; i++) {
            for (int j = 0; j < assentosPorFileira; j++) {
                this.poltronas[i][j] = 'L';
            }
        }
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public char[][] getPoltronas() {
        return poltronas;
    }

    public void setPoltronas(char[][] poltronas) {
        this.poltronas = poltronas;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }
}