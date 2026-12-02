package br.edu.cefetmg.fabrica;

import br.edu.cefetmg.fabrica.modelo.NucleoEnergia;
import br.edu.cefetmg.fabrica.modelo.Posicao;
import br.edu.cefetmg.fabrica.modelo.Robo;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RoboTest {

    @Test
    void deveRecarregarSemUltrapassarEnergiaMaxima() {
        Robo robo = new Robo(new Posicao(0, 0), 80, 100);

        robo.recarregar(50);

        assertEquals(100, robo.getEnergia());
    }

    @Test
    void deveConsumirEnergiaSemFicarNegativa() {
        Robo robo = new Robo(new Posicao(0, 0), 20, 100);

        robo.consumirEnergia(50);

        assertEquals(0, robo.getEnergia());
    }

    @Test
    void deveColetarNucleoApenasUmaVez() {
        Robo robo = new Robo(new Posicao(0, 0), 100);
        NucleoEnergia nucleo = new NucleoEnergia(new Posicao(1, 1));

        nucleo.aoInteragir(robo);
        nucleo.aoInteragir(robo);

        assertEquals(1, robo.getNucleosColetados());
        assertTrue(robo.temEnergia());
    }

    @Test
    void deveLancarExcecaoParaRecargaNegativa() {
        Robo robo = new Robo(new Posicao(0, 0), 100);

        assertThrows(IllegalArgumentException.class, () -> robo.recarregar(-10));
    }
}
