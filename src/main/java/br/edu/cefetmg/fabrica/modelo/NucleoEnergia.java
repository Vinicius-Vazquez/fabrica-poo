package br.edu.cefetmg.fabrica.modelo;

public class NucleoEnergia extends Entidade {
    private boolean coletado;

    public NucleoEnergia(Posicao posicao) {
        super(posicao, 'N', false);
        this.coletado = false;
    }

    public boolean isColetado() {
        return coletado;
    }

    @Override
    public void aoInteragir(Robo robo) {
        if (robo == null) {
            throw new IllegalArgumentException("Robo nao pode ser nulo.");
        }
        if (!coletado) {
            this.coletado = true;
            robo.coletarNucleo();
        }
    }
}