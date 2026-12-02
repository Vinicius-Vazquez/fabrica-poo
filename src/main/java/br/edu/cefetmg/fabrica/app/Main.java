package br.edu.cefetmg.fabrica.app;

import br.edu.cefetmg.fabrica.servico.MotorFabrica;

public class Main {
    public static void main(String[] args) {
        MotorFabrica jogo = new MotorFabrica(8, 8, 3);
        System.out.println("Estado inicial: " + jogo.getEstado());
        System.out.println("Energia do robo: " + jogo.getRobo().getEnergia());
        // TODO: loop simples de leitura de comandos (W/A/S/D) no console
    }
}