import java.util.ArrayList;
import java.util.List;

// T de type
// <> Placeholder que nos permiti a definir uma tipagem futuramente
// no momento isso é generico

public class No<T> {
    private T valor;
    private List<No<T>> filhos;

    //Criando o No raiz
    public No(T valor){
        this.valor = valor;
        this.filhos = new ArrayList<>();
    }

    public T getValor(){
        return valor;
    }

    public List<No<T>> getFilhos(){
        return filhos;
    }

    //Adicionando nós
    public void addFilhos(No<T> f){
        filhos.add(f);
    }

}