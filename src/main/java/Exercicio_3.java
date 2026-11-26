
import java.util.Scanner;

public class Exercicio_3 {
    
 public static void main(String[] args) {
     
        Scanner sc = new Scanner(System.in);
        int[] vetor = new int[7];
        int[] original = new int[7];

 
        for (int i = 0; i < 7; i++) {
            System.out.print("Digite o " + (i + 1) + "o numero: ");
            vetor[i] = sc.nextInt();
            original[i] = vetor[i];}


        
        for (int i = 0; i < 6; i++) {
            int menor = i;
            for (int j = i + 1; j < 7; j++) {
                if (vetor[j] < vetor[menor]) {
                    menor = j;}
            }
            
            
            int aux = vetor[i];
            vetor[i] = vetor[menor];
            vetor[menor] = aux;}
        

            System.out.println("Vetor inicial:");
            for (int i = 0; i < 7; i++) {
            System.out.print(original[i] + " ");
        }

             System.out.println();
             System.out.println("Vetor ordenado (crescente):");
            for (int i = 0; i < 7; i++) {
            System.out.print(vetor[i] + " ");}
            System.out.println();

            sc.close();
            
    }
}
