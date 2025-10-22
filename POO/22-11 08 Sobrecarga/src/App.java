public class App {
    public static void main(String[] args) throws Exception {
        // Criando o objeto

        // Instanciando uma classe com um construtor vazio
        Endereco e = new Endereco();
    

        // Instanciando uma classe com um construtor Completo
        Endereco e1 = new Endereco(1212, 12, "alguma rua", "algum bairro", "alguma cidade",
         "Algum complemento", "Algum ponto de referencia");

        // Instanciando uma classe com um construtor Flexivel
        Endereco e2 = new Endereco(1212121, "rua das primas", "Felicidade", "Alegria");

        System.out.println(e.getLogradouro());
        System.out.println(e1.getLogradouro());
        System.out.println(e2.getLogradouro());
}
        }

        
