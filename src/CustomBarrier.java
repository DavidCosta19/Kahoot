public class CustomBarrier {

    private final int totalJogadoresPorEquipa;
    private int jogadoresQueResponderam;

    public CustomBarrier(int totalJogadoresPorEquipa) {
        this.totalJogadoresPorEquipa = totalJogadoresPorEquipa;
        this.jogadoresQueResponderam = 0;
    }

    public synchronized boolean await(Equipa equipa) {
        jogadoresQueResponderam++;

        if (jogadoresQueResponderam >= totalJogadoresPorEquipa) {
            jogadoresQueResponderam = 0;
            notifyAll();
            return true;
        }

        try {
            wait();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return true;
    }

    public int calcularPontuacao(Equipa equipa, Pergunta p) {
        // Lógica: se todos acertaram, pontos dobrados
        // Caso contrário, melhor pontuação de um membro da equipa
        return 0;
    }
}
