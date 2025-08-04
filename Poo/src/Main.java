import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    
    //            O void determina que o metódo não retorna nada , já a string args informa ao código que ele recebe argumentos
    public static void main(String[] args) {

var male = new Person("João ");
male.intAge();




        var female = new Person("Maria");
female.intAge();
        female.intAge();



        System.out.println("Male name : " +male.getName() + "age : " + male.getAge());
        System.out.println("Female name : " +female.getName() + "age : " + female.getAge());
    }
}

//O static determina que seu metódo não pertence exatamente a sua instância , voce não irá usar a sua instância para acessá-lo, você irá usar a sua classe 