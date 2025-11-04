import java.util.Arrays;

public class analisador {
    private long comparacoesRecursivas;
    private long trocasRecursivas;

    private long[] bubbleSortComMetricas(int[] vetor) {
        long comparacoes = 0;
        long trocas = 0;
        int n = vetor.length;
        boolean trocou;
        for (int i = 0; i < n - 1; i++) {
            trocou = false;
            for (int j = 0; j < n - i - 1; j++) {
                comparacoes++;
                if (vetor[j] > vetor[j + 1]) {
                    int temp = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = temp;
                    trocas++;
                    trocou = true;
                }
            }
            if (!trocou) break;
        }
        return new long[]{comparacoes, trocas};
    }

    private long[] insertionSortComMetricas(int[] vetor) {
        long comparacoes = 0;
        long trocas = 0;
        int n = vetor.length;
        for (int i = 1; i < n; ++i) {
            int chave = vetor[i];
            int j = i - 1;
            while (j >= 0) {
                comparacoes++;
                if (vetor[j] > chave) {
                    vetor[j + 1] = vetor[j];
                    trocas++;
                    j = j - 1;
                } else {
                    break;
                }
            }
            vetor[j + 1] = chave;
            if (i != j + 1) {
                trocas++;
            }
        }
        return new long[]{comparacoes, trocas};
    }
    
    private void merge(int[] vetor, int esquerda, int meio, int direita) {
        int n1 = meio - esquerda + 1;
        int n2 = direita - meio;
        int[] E = new int[n1];
        int[] D = new int[n2];
        for (int i = 0; i < n1; ++i) E[i] = vetor[esquerda + i];
        for (int j = 0; j < n2; ++j) D[j] = vetor[meio + 1 + j];
        int i = 0, j = 0;
        int k = esquerda;
        while (i < n1 && j < n2) {
            comparacoesRecursivas++;
            if (E[i] <= D[j]) {
                vetor[k++] = E[i++];
            } else {
                vetor[k++] = D[j++];
            }
            trocasRecursivas++;
        }
        while (i < n1) {
            vetor[k++] = E[i++];
            trocasRecursivas++;
        }
        while (j < n2) {
            vetor[k++] = D[j++];
            trocasRecursivas++;
        }
    }

    private void mergeSort(int[] vetor, int esquerda, int direita) {
        if (esquerda < direita) {
            int meio = esquerda + (direita - esquerda) / 2;
            mergeSort(vetor, esquerda, meio);
            mergeSort(vetor, meio + 1, direita);
            merge(vetor, esquerda, meio, direita);
        }
    }
    
    private int partition(int[] vetor, int inicio, int fim) {
        int pivo = vetor[fim];
        int i = (inicio - 1);

        for (int j = inicio; j < fim; j++) {
            comparacoesRecursivas++;
            if (vetor[j] < pivo) {
                i++;
                int temp = vetor[i];
                vetor[i] = vetor[j];
                vetor[j] = temp;
                trocasRecursivas++;
            }
        }
        int temp = vetor[i + 1];
        vetor[i + 1] = vetor[fim];
        vetor[fim] = temp;
        trocasRecursivas++;
        return i + 1;
    }

    private void quickSort(int[] vetor, int inicio, int fim) {
        if (inicio < fim) {
            int pi = partition(vetor, inicio, fim);
            quickSort(vetor, inicio, pi - 1);
            quickSort(vetor, pi + 1, fim);
        }
    }

    public ResultadoAnalise executarEmedirTempo(int[] vetorOriginal, String algoritmo, int tamanhoVetor) {
        int[] vetorCopia = vetorOriginal.clone();
        long tempoInicio = System.nanoTime();
        long comparacoes = 0;
        long trocas = 0;

        if (algoritmo.equals("Bubble Sort")) {
            long[] metricas = bubbleSortComMetricas(vetorCopia);
            comparacoes = metricas[0];
            trocas = metricas[1];
        } else if (algoritmo.equals("Insertion Sort")) {
            long[] metricas = insertionSortComMetricas(vetorCopia);
            comparacoes = metricas[0];
            trocas = metricas[1];
        } else if (algoritmo.equals("Merge Sort")) {
            comparacoesRecursivas = 0;
            trocasRecursivas = 0;
            mergeSort(vetorCopia, 0, vetorCopia.length - 1);
            comparacoes = comparacoesRecursivas;
            trocas = trocasRecursivas;
        } else if (algoritmo.equals("Quick Sort")) {
            comparacoesRecursivas = 0;
            trocasRecursivas = 0;
            quickSort(vetorCopia, 0, vetorCopia.length - 1);
            comparacoes = comparacoesRecursivas;
            trocas = trocasRecursivas;
        }

        long tempoFim = System.nanoTime();
        long tempoExecucaoMs = (tempoFim - tempoInicio) / 1_000_000;

        return new ResultadoAnalise(algoritmo, tamanhoVetor, tempoExecucaoMs, comparacoes, trocas);
    }
}