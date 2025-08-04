public sealed abstract class Employee permits Mananger, Salesman  { //uma classe selead é uma classe selada que contém regras que permitem subclasses
//Uma classe abstrata é uma classe que não permite ser instanciada
    protected String code;
    protected String name ;
     protected String adress;
     protected int age;
     protected double salary;
     //o protected é um modificador de acesso das instancias. Enquanto publico te da acesso á qualquer lugar do código, o privado dentro da classe , o protected é um pouco mais restritivo que o public mas dá um pouco mais de acesso que o private , o protected não permite acesso de fora de sua classe a menos que a classe que estaja tentando acessar o código esteja herdando dela mesma, o protected vc consegue acessar propriedades estando no mesmo package;

    public Employee(String code, String name, String adress, int age, double salary) {
        this.code = code;
        this.name = name;
        this.adress = adress;
        this.age = age;
        this.salary = salary;
    }   //para uma classe que possui construtores possa ser instanciada ela precisa ser instanciada a partir de seus construtores como é o caso da linha de cima


    public Employee() {
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAdress() {
        return adress;
    }

    public void setAdress(String adress) {
        this.adress = adress;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public abstract double getFullSalary();

}
