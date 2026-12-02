package br.edu.cefetmg.fabrica.modelo;

public class CelulaEnergia extends Entidade {
    private final int valorRecarga;

    public CelulaEnergia(Posicao posicao, int valorRecarga) {
        super(posicao, 'E', false);
        if (valorRecarga <= 0) {
            throw new IllegalArgumentException("Valor de recarga deve ser positivo.");
        }
        this.valorRecarga = valorRecarga;
    }

    @Override
    public void aoInteragir(Robo robo) {
        // TODO: aplicar recarga no robo
        robo.recarregar(valorRecarga);
    }
}