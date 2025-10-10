import java.util.Scanner;

public class Matriz {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[12][12];
        int coluna = sc.nextInt();
        String operacao = sc.next();
        float soma = 0;
        float media = 0;
        int contador = 0;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j< matriz[i].length; j++) {
                int numero = sc.nextInt();
                matriz[i][j] = numero;
            }
        }

        for (int i = 0; i < matriz.length; i++) {
            for (int j = coluna; j== coluna; j++) {
                if (operacao.equals("S")){
                     soma += matriz[i][coluna];
                } else if (operacao.equals("M")){
                    soma += matriz[i][coluna];
                    contador++;
                    media = soma/contador;
                }
            }

        }
        if(operacao.equals("S")){
            String resultado = String.format("%.1f", soma);
            System.out.println(resultado);
        } else{
            String resultado = String.format("%.1f", media);
            System.out.println(resultado);
        }
    }

}