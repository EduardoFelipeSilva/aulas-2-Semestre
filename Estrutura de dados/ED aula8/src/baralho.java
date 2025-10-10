import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

    public class baralho {
    public static void main(String[] args) throws Exception {
        Queue<Integer> cartas = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        int carta = sc.nextInt();
        cartas.offer(carta);

        for(int i = 1; i <= carta; i++){
            cartas.offer(i);
        }

        int removidos = cartas.poll();

                int i = 1;
        for(Integer cart: cartas){
            System.out.println("Posição da fila ["+i+"]"+cartas);
            i++;
        }

        }

    }