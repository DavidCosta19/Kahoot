import java.util.ArrayList;
import java.util.List;

public class GameState {

    private final List<Jogador> jogadores;
    private final List<Equipa> equipas;
    private final List<Pergunta> perguntas;
    private int perguntaAtual;

    private ModifiedCountdownLatch latch;
    private CustomBarrier barrier;

    public GameState(List<Equipa> equipas, List<Pergunta> perguntas) {
        this.jogadores = new ArrayList<>();
        this.equipas = equipas;
        this.perguntas = perguntas;
        this.perguntaAtual = 0;
    }

    public synchronized void addPlayer(Jogador jogador) {
        jogadores.add(jogador);
    }

    public synchronized void removePlayer(Jogador jogador) {
        jogadores.remove(jogador);
    }

    public Equipa getEquipaPeloNome(String nome) {
        for (Equipa e : equipas) {
            if (e.getNome().equals(nome))
                return e;
        }
        return null;
    }

    public void playerAnswered(Jogador jogador, int resposta) {
        Pergunta p = perguntas.get(perguntaAtual);

        if (p.isIndividual()) {
            int pontos = calcularPontosIndividual(jogador, p, resposta);
            jogador.adicionarPontos(pontos);
            latch.countdown();
        } else {
            jogador.getEquipa().guardarResposta(jogador, resposta);
            if (barrier.await(jogador.getEquipa())) {
                int pontosEquipe = calcularPontos(jogador.getEquipa(), p);
                for (Jogador j : jogador.getEquipa().getJogadores()) {
                    j.adicionarPontos(pontosEquipe);
                }
            }
        }
    }

    private int calcularPontosIndividual(Jogador jogador, Pergunta p, int resposta) {
        int pontos = (resposta == p.getRespostaCorreta()) ? p.getPontos() : 0;

        // Aplicar fator de bonificação do ModifiedCountdownLatch
        int bonus = latch.getBonusFactor();
        if (jogador.getTempoResposta() == latch.getPrimeirosTempos(0)) {
            pontos *= bonus;
        }

        return pontos;
    }

    // Exemplo de cálculo de pontos de equipa
    private int calcularPontosEquipa(Equipa equipa, Pergunta p) {
        return barrier.calcularPontuacao(equipa, p);
    }

    // Avançar para a próxima pergunta
    public void proximaPergunta() {
        perguntaAtual++;
        if (perguntaAtual < perguntas.size()) {
            Pergunta p = perguntas.get(perguntaAtual);
            if (p.isIndividual()) {
                latch = new ModifiedCountdownLatch(...); // inicializar com parâmetros
            } else {
                barrier = new CustomBarrier(...);        // inicializar com parâmetros
            }
        }
    }

    public List<Jogador> getJogadores() {
        return jogadores;
    }

    public int getPerguntaAtual() {
        return perguntaAtual;
    }
}
