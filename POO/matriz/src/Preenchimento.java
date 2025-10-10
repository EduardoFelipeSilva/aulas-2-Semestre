import java.util.Scanner;

public class Preenchimento {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        int[] vetor = new int[10];
        int numero = sc.nextInt();
        vetor[0] = numero;
        for (int i = 0; i < vetor.length; i++) {
            if (i > 0){
           vetor[i] = vetor[i-1] + vetor[i-1];
           }
        }
        for (int i = 0; i < vetor.length; i++) {
            System.out.printf("N["+ i +"] = "+ vetor[i]+ "\n");
        }
    }

}