package br.edu.fateczl.bubblesort;

public class Ordenacao {
    public Ordenacao() {
        super();
    }

    public static void bubbleSort(int[] vetor) {
        if (vetor == null) {
            return;
        }
        int n = vetor.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (vetor[j] > vetor[j + 1]) {
                    int temp = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = temp;
                }
            }
        }
    }

    public static void mergeSort(int[] vetor) {
        if (vetor == null || vetor.length < 2) {
            return;
        }
        ordenarPorMesclagem(vetor, 0, vetor.length - 1);
    }

    private static void ordenarPorMesclagem(int[] vetor, int esquerda, int direita) {
        if (esquerda < direita) {
            int meio = esquerda + (direita - esquerda) / 2;
            ordenarPorMesclagem(vetor, esquerda, meio);
            ordenarPorMesclagem(vetor, meio + 1, direita);
            mesclar(vetor, esquerda, meio, direita);
        }
    }

    private static void mesclar(int[] vetor, int esquerda, int meio, int direita) {
        int[] vetorAuxiliar = new int[vetor.length];
        for (int i = esquerda; i <= direita; i++) {
            vetorAuxiliar[i] = vetor[i];
        }

        int i = esquerda;
        int j = meio + 1;
        int k = esquerda;

        while (i <= meio && j <= direita) {
            if (vetorAuxiliar[i] <= vetorAuxiliar[j]) {
                vetor[k] = vetorAuxiliar[i];
                i++;
            } else {
                vetor[k] = vetorAuxiliar[j];
                j++;
            }
            k++;
        }

        while (i <= meio) {
            vetor[k] = vetorAuxiliar[i];
            i++;
            k++;
        }
    }
}
