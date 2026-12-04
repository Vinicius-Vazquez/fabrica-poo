# AETHER-CORE // Resgate Robótico (`fabrica-poo`)

Projeto desenvolvido para a disciplina de **Laboratório de Programação Orientada a Objetos (LPOO)** — **CEFET-MG** (Campus Divinópolis), aplicando modelagem orientada a objetos em Java com interface em modo texto (console) e interface gráfica opcional em Swing.

## Integrantes da Dupla
* **Vinicius Souza Vazquez**
* **[Nome do(a) Segundo(a) Integrante]**

---

## Descrição e Ambientação
Após uma pane sistêmica na rede de automação da **Fábrica AETHER-CORE**, seus 10 setores ficaram isolados e com **Núcleos de Energia** instáveis espalhados pela planta. O jogador controla uma **Unidade Autônoma de Resgate** em um tabuleiro em grade, precisando coletar todos os núcleos do setor, gerenciar sua energia interna e alcançar o portal de saída antes que a carga acabe.

Para conhecer a história completa da missão, consulte o arquivo [`LORE.md`](LORE.md).

---

## Regras Básicas do Jogo
1. **Movimentação e Custo de Turno:** O robô inicia na posição `(0, 0)` e pode se mover uma casa por turno nas direções cima (`W`), baixo (`S`), esquerda (`A`) e direita (`D`). Cada movimento válido avança 1 turno e consome energia (`2` pontos nas fases 1 a 6; `3` pontos nas fases 7 a 10).
2. **Coleta de Núcleos (`N` / `◆`):** Ao passar sobre um núcleo, o robô o coleta automaticamente.
3. **Recarga de Energia (`E` / `+`):** Ao passar sobre uma célula de energia, o robô recupera carga até o limite máximo de sua bateria.
4. **Perigos (`P` / `▲`):** Ao atravessar uma zona de perigo, o robô sofre drenagem adicional de energia.
5. **Condição de Vitória:** Coletar **todos os núcleos do setor** e alcançar a **Saída / Portal (`S` / `◎`)** na posição `(linhas - 1, colunas - 1)` com energia maior que zero. No modo gráfico, há **10 fases progressivas** (de `4x4` até `8x8`).
6. **Condição de Derrota:** A energia do robô chegar a `0` antes de concluir o objetivo do setor.

---

## Arquitetura e Conceitos de POO Aplicados
O projeto está organizado em três pacotes principais sob `br.edu.cefetmg.fabrica`:

* **`modelo`:** Classes de domínio encapsuladas (`Posicao`, `Entidade`, `Interagivel`, `Robo`, `NucleoEnergia`, `CelulaEnergia`, `Perigo`), aplicando **herança** (`Entidade` como classe abstrata base), **interface e polimorfismo** (`Interagivel#aoInteragir(Robo)` sobrescrito por cada elemento do mapa) e **validação de estado** com lançamento de exceções (`IllegalArgumentException`, `NullPointerException`).
* **`servico`:** Regras de negócio desacopladas da interface (`MotorFabrica` e `EstadoJogo`), aplicando **composição** (`MotorFabrica` compõe `Robo`, `Posicao` e a matriz `Entidade[][]`) e controle do ciclo de turnos, colisões e condições de término.
* **`app`:** Camada de interação com o usuário separada das regras do jogo, contendo o modo console (`Main`) e a interface gráfica Swing (`MainGrafico` e `JanelaFabrica`).

---

## Como Compilar e Executar

### Pré-requisitos
* **Java JDK 21** (ou compatível configurado no `pom.xml`)
* **Apache Maven 3.8+**

### 1. Compilar e rodar os testes automatizados (JUnit 5)
Na raiz do projeto (`fabrica-poo`), execute:

2. Executar o jogo via Terminal (Modo Console)

mvn clean compile exec:java -Dexec.mainClass="br.edu.cefetmg.fabrica.app.Main

(Ou execute a classe br.edu.cefetmg.fabrica.app.Main diretamente pela IDE).

3. Executar o jogo com Interface Gráfica (Swing — 10 Fases)

mvn clean compile exec:java -Dexec.mainClass="br.edu.cefetmg.fabrica.app.MainGrafico

(Ou execute a classe br.edu.cefetmg.fabrica.app.MainGrafico diretamente pela IDE).

Controles
Modo Console: W (cima), A (esquerda), S (baixo), D (direita), Q (sair).

Modo Gráfico: W/A/S/D ou Setas direcionais (mover), R (reiniciar fase), Enter ou N (avançar para a próxima fase após vencer).