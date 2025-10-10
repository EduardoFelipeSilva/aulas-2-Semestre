import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        int[] vetor = new int[10];

        for (int i = 0; i < vetor.length; i++) {
            int numero = sc.nextInt();
            if (numero <=0) {
                numero = 1;
                vetor[i] = numero;
            }else {
                vetor[i] = numero;
                }
            }
        for (int i = 0; i < vetor.length; i++) {
            System.out.printf("X["+ i +"] = "+ vetor[i]+ "\n");
        }
        }

    }