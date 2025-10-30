public class Jogador {

    private final String username;
    private final Equipa equipa;
    private double score;
    private boolean respondeuPerguntaAtual;
    private int ultimaResposta;
    private long tempoResposta;
    private boolean conectado;

    public Jogador(String username, Equipa equipa) {
        this.username = username;
        this.equipa = equipa;
        this.score = 0;
        this.respondeuPerguntaAtual = false;
        this.ultimaResposta = -1;
        this.tempoResposta = 0;
        this.conectado = true;
    }

    public String getUsername() {
        return username;
    }

    public Equipa getEquipa() {
        return equipa;
    }

    public double getScore() {
        return score;
    }

    public void adicionarPontos(double pontos) {
        this.score = score + pontos;
    }

    public boolean getRespondeuPerguntaAtual() {
        return respondeuPerguntaAtual;
    }

    public int getUltimaResposta() {
        return ultimaResposta;
    }

    public void setUltimaResposta(int resposta) {
        this.ultimaResposta = resposta;
    }

    public void setRespondeuPerguntaAtual(boolean b) {
        this.respondeuPerguntaAtual = b;
    }

    public long getTempoResposta() {
        return tempoResposta;
    }

    public void setTempoResposta(long tempo) {
        this.tempoResposta = tempo;
    }

    public boolean isConnected() {
        return conectado;
    }

    public void setConnected(boolean connected) {
        this.conectado = connected;
    }
}
