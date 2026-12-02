package br.edu.cefetmg.fabrica.modelo;

public class NucleoEnergia extends Entidade {
    private boolean coletado;

    public NucleoEnergia(Posicao posicao) {
        super(posicao, 'N', false);
        this.coletado = false;
    }

    @Override
    public void aoInteragir(Robo robo) {
        // TODO: coletar nucleo apenas uma vez
        if (!coletado) {
            coletado = true;
            robo.coletarNucleo();
        }
    }
}