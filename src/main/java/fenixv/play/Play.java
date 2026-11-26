package fenixv.play;

import java.io.File;
import java.util.Scanner;
import java.io.IOException;
import java.io.FileNotFoundException;
import fenixv.ui.Menu;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class Play
{
    // Vetor números vai amazenar os mesmos números no CSV.
    public static int[] numeros;
    // Uma matriz de Aleatório
    public static long[][] dadosA;
    // Uma matriz de Crescente
    public static long[][] dadosC;
    // Uma matriz de Decrescente
    public static long[][] dadosD;
    // Uma matriz de Duplicidade
    public static long[][] dadosDup;
    // Esse vetor é exclusivo para aleatório que vai amazenar os mesmos valores.
    public static int[] vetorAleatorio;
    // Esse vetor é exclusivo para duplicidade que vai amazenar os mesmos valores.
    public static int[] vetorDuplicidade;
    
    
    // Inicializa o vetor numeros, a matriz de dados, e a interface de usuário.
    public static void main(String[] args) throws IOException {
        executandoUTF();
        numeros = lerCSV();
        dadosA = new long[5][15];
        dadosC = new long[5][15];
        dadosD = new long[5][15];
        dadosDup = new long[5][15];
        Menu ui = new Menu();
        ui.init();
    }
    
    // Lê o arquivo "numeros.csv", e armazena todos os seus numeros no vetor numeros[]
    public static int[] lerCSV() throws IOException {
        Scanner reader;
        try {reader = new Scanner(new File("numeros.csv"));}
        catch (FileNotFoundException ex){
            System.out.println("Arquivo não encontrado. Err: " + ex.getMessage());
            System.exit(0);
            return null;
        }
        
        int index = 0;
        reader.useDelimiter(",");
        int[] arr = new int[1000000];
        while (reader.hasNext()){
            arr[index] = reader.nextInt();
            index++;
        }
        return arr;
    }
    
    // Gera um vetor do tamanho especificado, com os numeros lidos do arquivo csv.
    public static int[] gerarVetor(int size){
        int[] arr = new int[size];
        for (int i = 0; i < size; i++){
            arr[i] = numeros[i];
        }
        return arr;
    }
    
    // Gera um vetor do tamanho especificado com números aleatórios.
    public static void gerarVetorAleatorio(int size){
        int[] array = new int[size];
        Random rand = new Random();

        for(int i = 0; i < size; i++){
            array[i] = rand.nextInt();
        }

        vetorAleatorio = array;
    }
    
    // Gera um vetor de duplicidade do tamanho especificado e salva seus valores.
    public static void gerarVetorDuplicidade(int size) {
        int[] array = new int[size];
        gerarVetorDuplicidade(array, 30);
    }
    
    // Gera uma quantidade de valores repetidos no vetor
    public static void gerarVetorDuplicidade(int[] vetor, int percentual) {
        Random rand = new Random();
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
            int posicao = rand.nextInt(unicos);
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
        vetorDuplicidade = vetor;
    }
    // Embaralha os elementos do vetor aleatoriamente
    public static void embaralhar(int[] vetor) {
        Random rand = new Random();
        int i = vetor.length - 1;

        while (i > 0) {
            int posicao = rand.nextInt(i + 1);
            int auxiliar = vetor[i];
            vetor[i] = vetor[posicao];
            vetor[posicao] = auxiliar;
            i--;
        }
    }
    
    // Configura o programa para exibir corretamente caracteres especiais usando UTF-8 de forma manual nas saídas (out) e os erros (err).
    public static void executandoUTF(){
        System.setOut(new PrintStream(new FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8));
        System.setErr(new PrintStream(new FileOutputStream(FileDescriptor.err), true, StandardCharsets.UTF_8));
    }
}