import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class App {
    public static void main(String[] args) throws Exception {
        filaPrioridade();
    }

    public static void filaPrioridade(){
        PriorityQueue<Integer> filaPrior = new PriorityQueue<>();
        filaPrior.add(5);
        filaPrior.add(10);
        filaPrior.add(1);
        filaPrior.add(2);
        filaPrior.add(15);

        System.out.println("Primeiro a ser atendido: "+filaPrior.peek());

        //Percorrendo uma fila de prioridade
        while(!filaPrior.isEmpty()){
            System.out.println(" "+filaPrior.poll());
        }
    }

    public static void filaSimples(){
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

    public static void filaDupla(){
        Deque<String> filaDupla = new ArrayDeque<>();
        //Deque: Double-Ended Queue (fila de duas pontas)

        //Adicionar elemento na fila
        //no fim
        filaDupla.addLast("Francisco");
        filaDupla.addLast("Daisy");
        filaDupla.addLast("Rogerio");

        //no inicio
        filaDupla.addFirst("Marcia");

        //exibir os elementos da fila em forma de texto
        System.out.println(filaDupla.toString());

        //exibir o primeiro elemento
        System.out.println(filaDupla.peekLast());

        //exibir o ultimo elemento 
        System.out.println(filaDupla.peekLast());

        //remover o primeiro elemento
        filaDupla.removeFirst();
        System.out.println(filaDupla.toString());

        //remover o ultimo elemento
        filaDupla.removeLast();
        System.out.println(filaDupla.toString());

        //LIFO e FIFO: fila dupla mistura esses dois conceitos
    }
}
