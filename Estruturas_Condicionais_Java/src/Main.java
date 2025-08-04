import  java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text

        // to see how IntelliJ IDEA suggests fixing it.
        // Estrutural condicional if e else
     var scanner = new Scanner(System.in);
        // System.out.println("Informe seu nome : ");
        //var name = scanner.next();
        // System.out.println("Informe sua idade : ");
        //var age = scanner.nextInt();
        //System.out.println("Voce é emancipado ? (s/n");
        //var isEmancipated = scanner.next().equalsIgnoreCase("s");


        //if(age >=18) {
        //  System.out.printf("%s, você tem  %s anos, voce pode dirigir \n",name, age);

        //}else if (age >= 16 && isEmancipated){
        //   System.out.printf("%s, apesar de voce ter %s anos voce é emancipado e pode dirigir \n  ", name, age );
        // }
        //else{
        //  System.out.printf("%s, você tem %s anos, você não pode dirigir \n ",name,age);
        //}

        //Estrutura Condicional switch e case
      //  System.out.println("Informe um número de 1 até 7 ");
        //var option = scanner.nextInt();
        //switch (option){
        //  case 1:
        //  case 7:
        //      System.out.println("Fim de semana uhuhuhuhuhuhuhu \\o/ ");
        //      break;
        //  case 2:
        //      System.out.println("Segunda");
        //      break;
        //  case 3:
        //      System.out.println("Terça");
        //      break;
        //  case 4:
        //      System.out.println("Quarta ");
        //      break;
        //  case 5:
        //      System.out.println("Quinta");
        //      break;
        //  case 6:
        //      System.out.println("Sexta");
        //      break;
        //  default:
        //      System.out.println("opção inválida");
        //}
        //Estrutura de repetição For

        for (;;){
            System.out.println("Digite um nome");
            var name = scanner.next();

            if(name.equalsIgnoreCase("exit") )break; //essa linha faz o seguinte: ela identifica se o usuario digitou exit se ele tiver digitado exit ele quebra o código automaticamente
            System.out.println(name);
        }
        for(var i=1; i<=100;i++ ){
            if(i == 100){
                System.out.println("Fim da Execução ");
                break; // o break interrompe seu fluxo  a keyword continue não interrompe o fluxo diferente do break que interrompe
            }
            System.out.println(i);
        }
        var name =" ";
        while(!name.equals("exit")){
            System.out.println("Infome um nome");
            name = scanner.next();
            System.out.println(name);
        }
        var nome =" ";
        while(!nome.equals("exit")) {
            System.out.println("Infome um nome");
            nome = scanner.next();
            System.out.println(nome);
        if(nome.equalsIgnoreCase("exit")) break;
        }// comparação de strings nao se usa == se usa o método equals.
        }
        }
       //Exceções (ou eventos que interrompem o fluxo de códigos  ) em Java
//Uma Exception é uma classe do Java que possui construtores
//Tipo: var stream =  new FileOutputStream(name ""); checked exceptions são exceções que são checadas no tempo de compilação de código(ou seja o compilador mostra esses erros)
//Tipo : System.out.println((10/0)); - AritmeticException - é uma exceção que vem da RunTimeException é um erro por tentar fazer divisão por zero , RuntimeException ocorre no tempo de execução de código ela interrompe a  execução e não mostra o erro dentro da parte visual do compilador RunTimeException o java não nos obriga a tratar ou seja é responsabilidade nossa fazer o devido tratamento de nossos erros
//O Throwable() é pai de todos os erros e Exceptionn dentro de nossos códigos
//Ordens de Exceções e erros de compilador:
//new Throwable(); -> Pai de exceptions e  errors
//new Exception(); ->Exception
// new OutOfMemoryError(); ou Error (); -> Errors
// new RunTimeException(); -> Unchecked vem do exception (aqui temos que prever possiveis exceções de códigos)
//CheckedException exemplo = FileNotFoundException();