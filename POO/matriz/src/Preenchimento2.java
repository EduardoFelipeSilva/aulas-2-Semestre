import java.util.Scanner;

public class Preenchimento2 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        int[] vetor = new int[1000];
        int numero = sc.nextInt();
        int contador = 0;
        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = contador;
            if (contador >= numero -1){
                contador= 0;
            } else {
                contador ++;
            }
        }

        for (int i = 0; i < vetor.length; i++) {
            System.out.printf("N["+ i +"] = "+ vetor[i]+ "\n");
        }
    }

}