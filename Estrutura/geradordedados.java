import java.util.Random;
import java.util.Arrays;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;

public class geradordedados {

    public int[] gerarVetorAleatorio(int tamanho) {
        Random random = new Random();
        int[] vetor = new int[tamanho];
        for (int i = 0; i < tamanho; i++) {
            vetor[i] = random.nextInt(tamanho * 10);
        }
        return vetor;
    }

    public int[] gerarVetorOrdenado(int tamanho) {
        int[] vetor = new int[tamanho];
        for (int i = 0; i < tamanho; i++) {
            vetor[i] = i * 2;
        }
        return vetor;
    }

    public int[] gerarVetorOrdemInversa(int tamanho) {
        int[] vetor = new int[tamanho];
        for (int i = 0; i < tamanho; i++) {
            vetor[i] = (tamanho - i) * 2;
        }
        return vetor;
    }
    
    public int[] lerVetorDeArquivo(String caminhoArquivo) throws FileNotFoundException {
        File arquivo = new File(caminhoArquivo);
        Scanner leitorDeArquivo = new Scanner(arquivo);
        ArrayList<Integer> listaNumeros = new ArrayList<>();
        
        while(leitorDeArquivo.hasNextInt()){
            listaNumeros.add(leitorDeArquivo.nextInt());
        }
        leitorDeArquivo.close();
        
        int[] vetor = new int[listaNumeros.size()];
        for(int i = 0; i < listaNumeros.size(); i++) {
            vetor[i] = listaNumeros.get(i);
        }
        System.out.println("Vetor lido do arquivo com " + vetor.length + " elementos.");
        return vetor;
    }

    public int[] gerarVetorSemiOrdenado(int tamanho) {
        int[] vetor = new int[tamanho];
        for (int i = 0; i < tamanho; i++) {
            vetor[i] = i * 2;
        }

        Random random = new Random();
        int numTrocas = tamanho / 10;
        for (int i = 0; i < numTrocas; i++) {
            int pos1 = random.nextInt(tamanho);
            int pos2 = random.nextInt(tamanho);
            int temp = vetor[pos1];
            vetor[pos1] = vetor[pos2];
            vetor[pos2] = temp;
        }
        return vetor;
    }
}