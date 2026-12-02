package br.edu.cefetmg.fabrica.modelo;

public class Robo extends Entidade {
    private final int energiaMaxima;
    private int energia;
    private int nucleosColetados;

    // Construtor encadeado via this(...) usando padrao da aula
    public Robo(Posicao posicaoInicial, int energiaMaxima) {
        this(posicaoInicial, energiaMaxima, energiaMaxima);
    }

    public Robo(Posicao posicaoInicial, int energiaInicial, int energiaMaxima) {
        super(posicaoInicial, 'R', true);
        if (energiaMaxima <= 0 || energiaInicial < 0 || energiaInicial > energiaMaxima) {
            throw new IllegalArgumentException("Valores de energia invalidos para o Robo.");
        }
        this.energiaMaxima = energiaMaxima;
        this.energia = energiaInicial;
        this.nucleosColetados = 0;
    }

    public int getEnergia() {
        return energia;
    }

    public int getEnergiaMaxima() {
        return energiaMaxima;
    }

    public int getNucleosColetados() {
        return nucleosColetados;
    }

    public boolean temEnergia() {
        return energia > 0;
    }

    public void recarregar(int quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException("Quantidade de recarga nao pode ser negativa.");
        }
        this.energia = Math.min(this.energiaMaxima, this.energia + quantidade);
    }

    public void consumirEnergia(int custo) {
        if (custo < 0) {
            throw new IllegalArgumentException("Custo de energia nao pode ser negativo.");
        }
        this.energia = Math.max(0, this.energia - custo);
    }

    public void coletarNucleo() {
        this.nucleosColetados++;
    }

    @Override
    public void aoInteragir(Robo robo) {
        // O proprio robo nao interage consigo mesmo como item de mapa
    }
}