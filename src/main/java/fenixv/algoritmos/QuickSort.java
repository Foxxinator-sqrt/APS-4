package fenixv.algoritmos;

// 1º DA ORDEM DE EXECUÇÃO (ID NA MATRIZ: 0)
public class QuickSort {

    // As variaveis garantem o resultado no final da classe algoritmo.
    static int movimentacoes = 0; // Variável que armazena a quantidade de movimentações decorrer do método que pode deslocar ou trocar de posições.
    static int comparacoes = 0; // Variável que armazena a quantidade de elementos que são comparados durante a ordenação da lista.

    public static long[][] executar(long[][] matriz, int quantidade, int[] vetor, int id) {
        movimentacoes = 0;
        comparacoes = 0;

        // Iniciando a contagem usando o método nanoTime() em nano segundos.
        long inicio = System.nanoTime();
        // Executando o algoritmo de QuickSort.
        quickSort(vetor, 0, vetor.length - 1, id);
        // Finalizando a contagem do tempo de execução.
        long fim = System.nanoTime();

        // Mostra o resultado do vetor completo já modificado em ordem crescente ao final da execução do algoritimo QuickSoft.
        if (quantidade < 1001) {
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
        switch (quantidade) {
            case 10000 ->
                offset = 3;
            case 100000 ->
                offset = 6;
            case 500000 ->
                offset = 9;
            case 1000000 ->
                offset = 12;
            default -> {
            }
        }
        matriz[0][offset] = (int) tempo;
        matriz[0][offset + 1] = movimentacoes;
        matriz[0][offset + 2] = comparacoes;
        // Retorna a matriz contendo os resultados do algoritmo pelo os números de elementos definidos.
        return matriz;
    }
    
    public static void quickSort(int[] vetor, int inicio, int fim, int id) {
        while (inicio < fim) {

            // Define o valor do meio do vetor como pivô.
            int pivo = vetor[inicio + (fim - inicio) / 2];

            // Define os limites para separar os valores.
            int menor = inicio;
            int atual = inicio;
            int maior = fim;

            // Percorre o vetor separando os valores menores, iguais e maiores que o pivô.
            while (atual <= maior) {
                comparacoes++;

                // Ordenação decrescente.
                if (id == 2) {
                    if (vetor[atual] > pivo) {
                        int auxiliar = vetor[atual];
                        vetor[atual] = vetor[menor];
                        vetor[menor] = auxiliar;

                        movimentacoes++;
                        menor++;
                        atual++;
                    } else {
                        comparacoes++;

                        if (vetor[atual] < pivo) {
                            int auxiliar = vetor[atual];
                            vetor[atual] = vetor[maior];
                            vetor[maior] = auxiliar;

                            movimentacoes++;
                            maior--;
                        } else {
                            atual++;
                        }
                    }
                } // Ordenação crescente.
                else {
                    if (vetor[atual] < pivo) {
                        int auxiliar = vetor[atual];
                        vetor[atual] = vetor[menor];
                        vetor[menor] = auxiliar;

                        movimentacoes++;
                        menor++;
                        atual++;
                    } else {
                        comparacoes++;

                        if (vetor[atual] > pivo) {
                            int auxiliar = vetor[atual];
                            vetor[atual] = vetor[maior];
                            vetor[maior] = auxiliar;

                            movimentacoes++;
                            maior--;
                        } else {
                            atual++;
                        }
                    }
                }
            }
            // Ordena primeiro a menor parte para evitar excesso de chamadas recursivas.
            if (menor - inicio < fim - maior) {
                quickSort(vetor, inicio, menor - 1, id);
                inicio = maior + 1;
            } else {
                quickSort(vetor, maior + 1, fim, id);
                fim = menor - 1;
            }
        }
    }
}
