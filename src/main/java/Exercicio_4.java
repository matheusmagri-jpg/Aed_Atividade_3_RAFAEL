
import java.util.Scanner;

public class Exercicio_4 {
        
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] vetor = new int[7];
        int[] original = new int[7];

      
        for (int i = 0; i < 7; i++) {
            System.out.print("Digite o " + (i + 1) + "o numero: ");
            vetor[i] = sc.nextInt();
            original[i] = vetor[i];
        }

   
        for (int i = 1; i < 7; i++) {
            int atual = vetor[i];
            int j = i - 1;

      
            while (j >= 0 && vetor[j] < atual) {
                vetor[j + 1] = vetor[j];
                j--;
            }
            vetor[j + 1] = atual;
        }
        

        System.out.println("Vetor inicial:");
        for (int i = 0; i < 7; i++) {
            System.out.print(original[i] + " ");}
        

        System.out.println();
        System.out.println("Vetor ordenado (decrescente):");
        for (int i = 0; i < 7; i++) {
            System.out.print(vetor[i] + " ");}
            System.out.println();

        sc.close();
        
    }
}
