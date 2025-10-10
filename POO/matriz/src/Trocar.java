import java.util.Scanner;

public class Trocar {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        int[] vetor = new int[20];

        for (int i = 19; i >= 0; i--) {
            int numero = sc.nextInt();
            vetor[i] = numero;
        }
        for (int i = 0; i < vetor.length; i++) {
            System.out.printf("N["+ i +"] = "+ vetor[i]+ "\n");
        }
    }

}