import Keyword.Client;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
      /*
  var client = new Client();
  client.setName("Jão");
        System.out.println(client.getName());
    } */
    }
}

//o modificador de acesso protected funciona através de herança e não de package, existem 2 relações que o protected te dá : ou voce tem uma relação em que sua classe está herdando os atributos de sua classe protected ou a sua classe tem que está no mesmo package;

//classes não são permitidas protected : protected class Mananger{} = Isso aqui é proibido , só pode fazer isso no corpo de sua classe ou seja nos metódos ou atributos

//metódos estáticos perdem acesso de outras areas de seu código inclusive do corpo da classe que possuir atributos ou metodos desse naipe, a variavel  instanciada que é estatica compartilha valores com outras variaveis que são estaticas

//Uma variavel que tem final não pode ser alterada seu valor , agora uma classe final não é herdada por nenhuma outra classe