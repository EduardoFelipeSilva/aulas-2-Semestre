import java.util.ArrayList;
import java.util.LinkedList;

public class App {
    public static void main(String[] args) throws Exception {
       listaSimples();
       listaEncadeada();
    }

    public static void listaSimples(){
        ArrayList<String> listaCompras = new ArrayList<>();

        //Adicionando elementos na lista
        listaCompras.add("Pão");
        listaCompras.add("Cafe");
        listaCompras.add("Leite");
        listaCompras.add("Manteiga");

        //Acessando um elemento da lista
        System.out.println(listaCompras.get(0));

        //Removendo um elemento da lista
        listaCompras.remove(1);

        //exibindo a lista
        System.out.println(listaCompras.toString());

        //obtendo o tamanho da lista
        System.out.println(listaCompras.size());

        //Verificando sre a lista esta vazia
        System.out.println(listaCompras.isEmpty());
    }

    public static void listaEncadeada(){

        LinkedList<String> veiculo = new LinkedList<>();

        //Adicionando elementos
        veiculo.add("Gol");
        veiculo.add("Uno");

        //Adicionando elementos no fim
        veiculo.addLast("HB20");
        veiculo.addLast("HRV");

        //Adicionando elementos no inicio
        veiculo.addFirst("Palio");
        veiculo.addFirst("Corsa");

        //Exibindo elementos
        System.out.println(veiculo.toString());

        //Removendo elementos da lista

        //no fim
        veiculo.removeLast();

        //no inicio
        veiculo.removeFirst();

        //uma posicao especifica
        veiculo.remove(0);

        //recuperando um veiculo
        System.out.println(veiculo.get(0));
        
        //Tamanho da lista
        System.out.println(veiculo.size());

        //Limpando a lista
        veiculo.clear();
        System.out.println(veiculo.size());
    }
}
