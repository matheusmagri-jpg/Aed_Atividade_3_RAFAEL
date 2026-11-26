
import java.util.Random;

public class Exercicio_1 {
    
     public static void main(String[] args) {
        Random r = new Random();
        int[] vetor = new int[15];
        int[] original = new int[15];

        
        for (int i = 0; i < 15; i++) {
            vetor[i] = r.nextInt(100);
            original[i] = vetor[i];
        }

        
        
        
        for (int i = 0; i < 14; i++) {
            int maior = i;
            for (int j = i + 1; j < 15; j++) {
                if (vetor[j] > vetor[maior]) {
                    maior = j;
                }
            }
            
            
            
            int aux = vetor[i];
            vetor[i] = vetor[maior];
            vetor[maior] = aux;
        }

        System.out.println("Vetor inicial:");
        for (int i = 0; i < 15; i++) {
            System.out.print(original[i] + " ");
        }

        
        
        System.out.println();
        System.out.println("Vetor ordenado (decrescente):");
        for (int i = 0; i < 15; i++) {
            System.out.print(vetor[i] + " ");
        }
        System.out.println();
        
    }
}