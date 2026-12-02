package br.edu.cefetmg.fabrica;

import br.edu.cefetmg.fabrica.servico.EstadoJogo;
import br.edu.cefetmg.fabrica.servico.MotorFabrica;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MotorFabricaTest {

    @Test
    void deveRejeitarGradeMenorQueTresPorTres() {
        assertThrows(IllegalArgumentException.class, () -> new MotorFabrica(2, 3, 1));
        assertThrows(IllegalArgumentException.class, () -> new MotorFabrica(3, 2, 1));
    }

    @Test
    void deveRejeitarQuantidadeInvalidaDeNucleos() {
        assertThrows(IllegalArgumentException.class, () -> new MotorFabrica(4, 4, 0));
        assertThrows(IllegalArgumentException.class, () -> new MotorFabrica(4, 4, -2));
    }

    @Test
    void deveBloquearMovimentoForaDosLimitesSemGastarTurno() {
        MotorFabrica motor = new MotorFabrica(4, 4, 2);

        assertFalse(motor.moverRobo(-1, 0));
        assertFalse(motor.moverRobo(0, -1));
        assertEquals(0, motor.getTurno());
        assertEquals(40, motor.getRobo().getEnergia());
        assertEquals(EstadoJogo.EM_ANDAMENTO, motor.getEstado());
    }

    @Test
    void deveAlcancaraVitoriaAoColetarTodosOsNucleosEIrParaSaida() {
        MotorFabrica motor = new MotorFabrica(4, 4, 2);

        // (0,0) -> (0,1) -> (0,2) [Energia +15] -> (1,2) [Nucleo 1] -> (1,1) [Perigo] -> (2,1) [Nucleo 2]
        assertTrue(motor.moverRobo(0, 1));
        assertTrue(motor.moverRobo(0, 1));
        assertTrue(motor.moverRobo(1, 0));
        assertTrue(motor.moverRobo(0, -1));
        assertTrue(motor.moverRobo(1, 0));
        assertEquals(2, motor.getRobo().getNucleosColetados());
        assertEquals(EstadoJogo.EM_ANDAMENTO, motor.getEstado());

        // (2,1) -> (3,1) -> (3,2) -> (3,3) [Saida]
        assertTrue(motor.moverRobo(1, 0));
        assertTrue(motor.moverRobo(0, 1));
        assertTrue(motor.moverRobo(0, 1));

        assertEquals(EstadoJogo.VITORIA, motor.getEstado());
    }

    @Test
    void deveEntrarEmDerrotaQuandoEnergiaAcabar() {
        MotorFabrica motor = new MotorFabrica(4, 4, 2);

        // Vai e volta entre (0,0) e (0,1) sem tocar na celula de energia em (0,2):
        // 2 passos = 4 de energia -> 20 movimentos = 40 de energia (zera no 20.o movimento)
        for (int i = 0; i < 10; i++) {
            assertTrue(motor.moverRobo(0, 1));
            assertTrue(motor.moverRobo(0, -1));
        }

        assertEquals(0, motor.getRobo().getEnergia());
        assertFalse(motor.getRobo().temEnergia());
        assertEquals(EstadoJogo.DERROTA, motor.getEstado());
    }
}