package fenixv.algoritmos;

import fenixv.play.Play;
import java.util.Random;

public class MergeSort {
    
    // As variaveis garantem o resultado no final da classe algoritmo.
    static int movimentacoes = 0; // Variável que armazena a quantidade de movimentações decorrer do método que pode deslocar ou trocar de posições.
    static int comparacoes = 0; // Variável que armazena a quantidade de elementos que são comparados durante a ordenação da lista.

    // Executa o algoritmo e armazena os resultados na matriz
    public static long[][] executar(long[][] matriz, int quantidade, int[] vetor, int id) {
        movimentacoes = 0;
        comparacoes = 0;

        
        // Gera valores aleatório com id = 0 ou duplicados coom id = 3;
        if(id == 0){
            vetor  = Play.gerarVetorAleatorio(quantidade);
        }
        else if (id == 3) {
            gerarDuplicidade(vetor, 30);
        }

        int[] listaInicial = vetor.clone();

        // Iniciando a contagem usando o método nanoTime() em nano segundos.
        long inicio = System.nanoTime();
        // Executando o algoritmo de MergeSort.
        mergeSort(vetor,  listaInicial, 0, vetor.length - 1, id);
        // Finalizando a contagem do tempo de execução.
        long fim = System.nanoTime();
        
        // Mostra o resultado do vetor completo já modificado em ordem crescente ao final da execução do algoritimo MergeSoft.
        if (quantidade < 1001){
            System.out.println();
            for (int n : vetor) {
                System.out.print(n + " ");
            }
        }

        // Exibe os resultados obtidos durante a execução do algoritmo.
        // A quantidade de movimentações realizadas e a quantidade de comparações ao total.
        System.out.println();
        // fim - inicio calcula o tempo total de execução todo algoritmo em nanosegundos antes da conversão.
        // A divisão por 1.000.000 converte o resultado de nanosegundos para milissegundos.
        long tempo = (fim - inicio);
        System.out.printf("\nTempo: %.3fms%n", (tempo / 1_000_000.0));
        System.out.println("Movimentações: " + movimentacoes);
        System.out.println("Comparações: " + comparacoes);
        
        // Define a posição exata das informações dos resultados usando a matriz para serem exibidas no menu principal na opção "Tabelas de comparações".
        // Graças ao offset que são definidas as posições das quantidades de elementos que são colunas e linhas representadas pelos algoritmos.
        int offset = 0;
        switch (quantidade){
            case 10000 -> offset = 3;
            case 100000 -> offset = 6;
            case 500000 -> offset = 9;
            case 1000000 -> offset = 12;
            default -> {
            }
        }
        matriz[1][offset] = (int)tempo;
        matriz[1][offset + 1] = movimentacoes;
        matriz[1][offset + 2] = comparacoes;
        // Retorna a matriz contendo os resultados do algoritmo pelo os números de elementos definidos.
        return matriz;
    }

    // Gera uma quantidade de valores repetidos no vetor
    public static void gerarDuplicidade(int[] vetor, int percentual) {
        Random random = new Random();
        int repetidos = vetor.length * percentual / 100;
        int unicos = vetor.length - repetidos;
        int[] valores = new int[unicos];
        int i = 0;

        // Preenche o vetor auxiliar com valores únicos
        while (i < unicos) {
            valores[i] = i + 1;
            i++;
        }

        // Insere valores repetidos no vetor principal
        i = 0;
        while (i < repetidos) {
            int posicao = random.nextInt(unicos);
            vetor[i] = valores[posicao];
            i++;
        }

        // Insere os valores únicos restantes
        i = repetidos;
        while (i < vetor.length) {
            vetor[i] = valores[i - repetidos];
            i++;
        }

        // Embaralha os valores do vetor
        embaralhar(vetor);
    }

    // Embaralha os elementos do vetor aleatoriamente
    public static void embaralhar(int[] vetor) {
        Random random = new Random();
        int i = vetor.length - 1;

        while (i > 0) {
            int posicao = random.nextInt(i + 1);
            int auxiliar = vetor[i];
            vetor[i] = vetor[posicao];
            vetor[posicao] = auxiliar;
            i--;
        }
    }

    // Divide o vetor em partes menores até chegar a elementos individuais
    public static void mergeSort(int[] vetor, int[] listaInicial, int inicio, int fim, int id) {
        if (inicio < fim) {
            int meio = (inicio + fim) / 2;
            mergeSort(vetor, listaInicial, inicio, meio, id);
            mergeSort(vetor, listaInicial, meio + 1, fim, id);

            // Junta as partes ordenadas
            insert(vetor, listaInicial, inicio, meio, fim, id);
        }
    }

    // Combina as partes do vetor respeitando a ordem escolhida
    public static void insert(int[] vetor, int[] listaInicial, int inicio, int meio, int fim, int id) {
        int i = inicio;
        int j = meio + 1;
        int k = inicio;

        // Compara os elementos das duas partes
        while (i <= meio && j <= fim) {
            comparacoes++;

            // ID 2: ordenação decrescente, do maior para o menor
            if (id == 2) {
                if (listaInicial[i] >= listaInicial[j]) {
                    vetor[k] = listaInicial[i];
                    i++;
                } else {
                    vetor[k] = listaInicial[j];
                    j++;
                }
            } else {
                // ordenação crescente ou aleatório, do menor para o maior
                if (listaInicial[i] <= listaInicial[j]) {
                    vetor[k] = listaInicial[i];
                    i++;
                } else {
                    vetor[k] = listaInicial[j];
                    j++;
                }
            }

            movimentacoes++;
            k++;
        }

        // Copia os elementos restantes da primeira parte
        while (i <= meio) {
            vetor[k] = listaInicial[i];
            movimentacoes++;
            i++;
            k++;
        }

        // Copia os elementos restantes da segunda parte
        while (j <= fim) {
            vetor[k] = listaInicial[j];
            movimentacoes++;
            j++;
            k++;
        }

        // Atualiza a lista auxiliar com os valores ordenados
        i = inicio;
        while (i <= fim) {
            listaInicial[i] = vetor[i];
            movimentacoes++;
            i++;
        }
    }
}