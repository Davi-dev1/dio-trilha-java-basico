package Keyword;

public class Client {
    //observe que essa classe está sem o modificador de acesso então ela está default ele não sendo publico não tem como captura-lo em outro lugar de nosso código ( como no caso a main)

    private String name;


    private int age;

  //  private Adress adress = new Adress();  // como esse elemento está na classe adress e estáno mesmo package que ele então o acesso a ele é liberado

    public String getName() {

        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
