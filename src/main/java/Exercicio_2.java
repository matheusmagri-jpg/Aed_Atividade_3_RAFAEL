
import java.util.Random;

public class Exercicio_2 {
    
     public static void main(String[] args) {
        Random r = new Random();
        int[] vetor = new int[10];
        int[] original = new int[10];

        
        for (int i = 0; i < 10; i++) {
            vetor[i] = r.nextInt(100);
            original[i] = vetor[i];
        }

     
        
        for (int i = 1; i < 10; i++) {
            int atual = vetor[i];
            int j = i - 1;

            
            
            while (j >= 0 && vetor[j] > atual) {
                vetor[j + 1] = vetor[j];
                j--;
            }
            vetor[j + 1] = atual;
        }
        
        

        System.out.println("Vetor inicial:");
        for (int i = 0; i < 10; i++) {
            System.out.print(original[i] + " ");
        }

        
        
        System.out.println();
        System.out.println("Vetor ordenado (crescente):");
        for (int i = 0; i < 10; i++) {
            System.out.print(vetor[i] + " ");}
            System.out.println();
        
    }
}