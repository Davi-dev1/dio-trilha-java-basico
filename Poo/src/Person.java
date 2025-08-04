import java.time.OffsetDateTime;

public class Person {



    private final  String name;
// Quando se declara uma variavel com "final" voce está declarando que ele possui valor constante, ou seja que seu valor não muda
    private  int age;
private int lastYearAgeInc = OffsetDateTime.now().getYear();




//public Person(){

//}//Quano não se tem nenhum contrutor definido objeto define que ele vai ter um contrutor sem parametros, quando a gente tem 2 um sem e um com, o objeto acessára obviamente a todos os construtores
    public Person(String name){  //Isso aqui é um construtor com parametros pois possui string name dentro dos parenteses
    this.name = name;
    this.age = 1;
    }


    public    String getName(){
        return this.name;
    }


        // se não usar o this o código vaisupor que você quer atribuir valor dentro do argumento do set dele e não do name lá de cima(linha 10)


    public int getAge() {
        return this.age;

    }

   public void intAge(){
       if(this.lastYearAgeInc >= OffsetDateTime.now().getYear()) return;

       this.age +=1;
       this.lastYearAgeInc = OffsetDateTime.now().getYear() -1;
        }


    }



    //Dentro do contetxo de metódo estatico(static) não podemos usar o this., as variaiveis estáticas não acessiveis com o this , pois elas não são variaveis que estão dentro da estância, voce declara ela no corpo da classe e são compartihadas assim como name também dentro do contexto estático não consegue ser acessada
    //Ou seja o contetxto de um metódo estático é ele não pertencer a uma instância e sim do próprio corpo da classe






//A classe é o molde ou estrutura que temos que a partir dela nos é possível gerar os objetos dentro de nosso programa, imagina um molde que se usa para fazer um prato ou um jarro  é tipo isso,já as instâncias seriam tudo isso concebido
//Não é legal deixarmos as nossas propriedades(que são esses public String name e o age ) desprotegidos então temos que proteger os dados que vão compor elas e isso fazemos com o get e setter

//O que define se o acesso ás propriedades será publico ou privado é justamente o public ou o private o public vai deixar com acesso da propriedade para todos os locais gerais , já o private vai deixa-lo privado assegurando a proteção dessas propriedades