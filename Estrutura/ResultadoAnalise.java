public class ResultadoAnalise {
    private long tempoExecucaoMs;
    private long comparacoes;
    private long trocas;
    private String nomeAlgoritmo;
    private int tamanhoVetor;

    public ResultadoAnalise(String nome, int tamanho, long tempo, long comps, long trcs) {
        this.nomeAlgoritmo = nome;
        this.tamanhoVetor = tamanho;
        this.tempoExecucaoMs = tempo;
        this.comparacoes = comps;
        this.trocas = trcs;
    }

    public String getNomeAlgoritmo() { return nomeAlgoritmo; }
    public int getTamanhoVetor() { return tamanhoVetor; }
    public long getTempoExecucaoMs() { return tempoExecucaoMs; }
    public long getComparacoes() { return comparacoes; }
    public long getTrocas() { return trocas; }
}