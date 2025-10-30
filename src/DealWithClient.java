public class DealWithClient extends Thread{

    private Jogador jogador;
    private GameState gameState;

    public DealWithClient(Jogador jogador, GameState gameState) {
        this.jogador = jogador;
        this.gameState = gameState;
    }

    public void run() {
        while(jogador.isConnected()) {
            synchronized(jogador) {
                try {
                    while(!jogador.getRespondeuPerguntaAtual())
                        jogador.wait();
                    gameState.playerAnswered(jogador, jogador.getUltimaResposta());
                    jogador.setRespondeuPerguntaAtual(false);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
    }

    public void submeteResposta(int resposta) {
        synchronized(jogador) {
            jogador.setUltimaResposta(resposta);
            jogador.setRespondeuPerguntaAtual(true);
            jogador.setTempoResposta(System.currentTimeMillis());
            jogador.notifyAll();
        }
    }
}