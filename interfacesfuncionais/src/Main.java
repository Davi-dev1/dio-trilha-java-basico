import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

//listoff retorna uma lista imutavel de elementos
    public static void main(String[] args) {
      List<User> users = List.of(new User(" Maria ",21),new  User(" João" , 32),new User(" Eduardo ", 40),new User(" Ana ", 19));
        //Uma lista é um tipo especial de comando que nós usamos para ele armazenar tipos e elementos dentro dele

    printStringValues(User::name,users);
    }
    //O unico metódo que o java permite trabalhar numa interface é o metódo default.


    private static void printStringValues(Function<User , String> callback,List<User> users){
        users.forEach(u -> System.out.println(callback.apply(u)));

    }
    //o metódo function recebe dois parametros um de entrada e outro de saida no caso acima ele recebe o User mas vai sair como resultado uma string
}
//uma interface funiconal precisa de um 1 metódo para ser implementado e voce pode ter vários outros metódos default
//O consumer é uma interface funcional e o objetivo dele é voce rodar uma função que não recebe argumento e não retorna nada