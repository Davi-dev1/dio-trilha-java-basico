public record Person(String name , int age ) {
        // os atributos são declarados dentro dos parenteses(e são também atributos)
//Um record é uma classe especial em que propriedades de instâncias são estritamente proibidas dentro de um record, ou seja ele não permite declarar no corpo dele as nossas propriedades só estaticos que ele permite;
//No record todo o atributo delcarado dentro dele(entre parentes) é declarado e usado no contrutor dele
//Os valores dados num record não são mutaveis , eles só são usados na leitura, ele é usado para trabalhar com valores imutaveis
//não permite construtores sem argumentos

public Person{

}

    public Person( String name) {
        this(name, 1);
    }

    public String getInfo(){
        return " Name " +name +" age : " +age;
    }

}

