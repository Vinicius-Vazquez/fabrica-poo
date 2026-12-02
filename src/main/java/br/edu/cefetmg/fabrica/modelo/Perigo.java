package br.edu.cefetmg.fabrica.modelo;

public class Perigo extends Entidade {
    private final int danoEnergia;

    public Perigo(Posicao posicao, int danoEnergia) {
        super(posicao, 'P', false);
        if (danoEnergia <= 0) {
            throw new IllegalArgumentException("Dano de energia deve ser positivo.");
        }
        this.danoEnergia = danoEnergia;
    }

    public int getDanoEnergia() {
        return danoEnergia;
    }

    @Override
    public void aoInteragir(Robo robo) {
        if (robo == null) {
            throw new IllegalArgumentException("Robo nao pode ser nulo.");
        }
        robo.consumirEnergia(danoEnergia);
    }
}