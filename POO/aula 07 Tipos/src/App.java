import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // Scanner sc = new Scanner(System.in);

        // System.out.println("Digite um numero: ");
        // int a =sc.nextInt();

        // System.out.println("Digite um numero: ");
        // int b =sc.nextInt();
        // OpAritmeticos(a, a);

        OpLogicos();
    }

    public static void OpLogicos(){
        Scanner sc = new Scanner(System.in);
                System.out.println("Digite um numero: ");
        int a =sc.nextInt();

        System.out.println("Digite um numero: ");
        int b =sc.nextInt();

        if (a>b){
            System.out.println("A é maior que B");
        }else if (a == b){
            System.out.println("A igual B");
        }
        else{
            System.out.println("B é maior que A");
        }
                if (a>=b){
            System.out.println("A é maior ou igual a B");
        }else{
            System.out.println("B é maior que A");
        }

    }


    public static void TiposPrimitivos(){
        // Inteiro
        int i = 5553200;
        short s = 13200;
        byte b = 100;
        long l = 555511000;

        // ponto flutuante
        float f = 3.14f;
        double d = 3.14;

        // texto
        char c= 'A'; //Utiliza aspas simples

        // Boolean
        boolean t = true;
        boolean fa = false;
    }

    public static void OpAritmeticos(double a, double b){
        // O + em numeros realiza a Soma
        // O + em numeros com texto realiza a Junção
        System.out.println("Soma"+ (a+b) );
        System.out.println("Subtração"+ (a-b) );
        System.out.println("Multiplicação"+ (a*b) );
        System.out.println("Divisão"+ (a/b) );
        System.out.println("Resto da divisaõ(Modulo)"+ (a%b) );
    }
}
