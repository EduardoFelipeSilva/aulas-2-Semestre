public class Endereco {
    private int numero;
    private long cep;
    private String logradouro, bairro, cidade, complemento, ponto_ref;

    // Contrutor completo: Tem a função em atribuir os valores em todos
    // Ele obriga todos os atributos recebem algum valor na instancia do objeto

    public Endereco ( long cep, int numero, String logradouro, String bairro, String cidade,
    String complemento, String ponto_ref) {
        this.cep = cep;
        this.numero = numero;
        this.logradouro = logradouro;
        this.bairro = bairro;
        this.cidade = cidade;
        this.complemento = complemento;
        this.ponto_ref = ponto_ref;

    }

    //  Construtor Flexivel: Apenas alguns atributos recebem um valor 
        public Endereco ( long cep, String logradouro, String bairro, String cidade) {
        this.cep = cep;
        this.logradouro = logradouro;
        this.bairro = bairro;
        this.cidade = cidade;

    }

        //  Construtor Vazio: nenhum atributos recebe valores na inicialização do objeto
        public Endereco () {

            // Esse construtor so faz sentido quando a metodos Setters
    }

    // Sobrecarga de construtor (Versionamento de Construtores):
    // Construtor completo + Construtor Flexivel + Construtor Vazio

    public String getLogradouro(){
        return logradouro;
    }
    public Long getCep(){
        return cep;
    }
    
}

