import java.util.LinkedList;
import java.util.Queue;

public class App {
    public static void main(String[] args) throws Exception {
        Queue<String> veiculos = new LinkedList<>();

        //adicionando veiculos na fila
        veiculos.offer("Corsa");
        veiculos.offer("Astra");
        veiculos.offer("Uno");
        veiculos.offer("Kwid");
        veiculos.offer("Mobi");

        //Visualizar o primeiro elemento da fila
        System.out.println(veiculos.peek());

        //remover o elemento da fila
        System.out.println(veiculos.poll());

        //Vereficar se a fila esta vazia
        System.out.println(veiculos.isEmpty());

        //Verificar o tamanho da fila
        System.out.println(veiculos.size());

        //Percorrer uma fila
        int i = 1;
        for(String veiculo: veiculos){
            System.out.println("Posição da fila ["+i+"]"+veiculos);
            i++;
        }

    }
}
