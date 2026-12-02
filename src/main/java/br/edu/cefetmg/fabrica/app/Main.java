package br.edu.cefetmg.fabrica.app;

import br.edu.cefetmg.fabrica.servico.EstadoJogo;
import br.edu.cefetmg.fabrica.servico.MotorFabrica;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MotorFabrica motor = new MotorFabrica(4, 4, 2);

        try (Scanner scanner = new Scanner(System.in)) {
            while (motor.getEstado() == EstadoJogo.EM_ANDAMENTO) {
                exibirHud(motor);
                System.out.print("Comando (W/A/S/D para mover, Q para sair): ");

                if (!scanner.hasNextLine()) {
                    break;
                }

                String entrada = scanner.nextLine().trim().toUpperCase(Locale.ROOT);
                if (entrada.isEmpty()) {
                    continue;
                }

                if ("Q".equals(entrada)) {
                    System.out.println("Partida encerrada pelo jogador.");
                    return;
                }

                int dLinha = 0;
                int dColuna = 0;
                boolean comandoValido = true;

                switch (entrada) {
                    case "W" -> dLinha = -1;
                    case "S" -> dLinha = 1;
                    case "A" -> dColuna = -1;
                    case "D" -> dColuna = 1;
                    default -> {
                        comandoValido = false;
                        System.out.println("Comando invalido. Use W, A, S, D ou Q.");
                    }
                }

                if (comandoValido) {
                    motor.moverRobo(dLinha, dColuna);
                }
            }

            exibirHud(motor);
            if (motor.getEstado() == EstadoJogo.VITORIA) {
                System.out.println("=== VITORIA! Todos os nucleos coletados e saida alcancada! ===");
            } else if (motor.getEstado() == EstadoJogo.DERROTA) {
                System.out.println("=== DERROTA! O robo ficou sem energia. ===");
            }
        }
    }

    private static void exibirHud(MotorFabrica motor) {
        System.out.println("\n----------------------------------------");
        System.out.println("Turno: " + motor.getTurno()
                + " | Estado: " + motor.getEstado()
                + " | Energia: " + motor.getRobo().getEnergia() + "/" + motor.getRobo().getEnergiaMaxima()
                + " | Nucleos: " + motor.getRobo().getNucleosColetados() + "/" + motor.getNucleosTotais());
        System.out.println("Legenda: R=Robo | S=Saida | N=Nucleo | E=Energia | P=Perigo | .=Vazio");
        System.out.println(motor.renderizarConsole());
        System.out.println("Status: " + motor.getUltimaMensagem());
    }
}