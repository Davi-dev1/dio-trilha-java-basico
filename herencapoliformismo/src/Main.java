//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.


        //Employee employee = new Employee();-- ele não poderia ser instanciado já que ele em sua classe está abstrato


      printEmployee(new Mananger());
      printEmployee(new Salesman());


   //comportamento para definição de herança usando extends dentro de uma classe:
     //*
        //  mananger.setName("João");
        //  mananger.setLogin("Joao");
        //     mananger.setPassword("123456789");
        //
        //        System.out.println(mananger.getName());
        //        System.out.println(mananger.getLogin());
        //        System.out.println(mananger.getPassword());
        //
        //
        //
        // mananger.setName("João");

        
        
        //polimorfismo : é a capacidade que a gente tem de ter um objeto podendo se comportar com outros objetos que estejam ligados numa hierarquia, dentro de um objeto ele tem varios tipos e o java o trata como seu tipo primitivo


    }

    public static void printEmployee(Employee employee) {

        System.out.println(employee.getClass().getCanonicalName());
    switch (employee){
        case Mananger mananger ->{
            mananger.setCode("123");

            mananger.setName("João");
            mananger.setSalary(5000);
            mananger.setLogin("Joao");
             mananger .setPassword("123456");
            mananger.setComission(1200);

            System.out.println(employee.getCode());
            System.out.println(employee.getSalary());
            System.out.println(employee.getName());
            System.out.println(mananger.getLogin());
            System.out.println(mananger.getPassword());
            System.out.println(mananger.getComission());
            System.out.println(mananger.getFullSalary(500 ));

        }
        case Salesman salesman ->{
            salesman.setCode("456");
            salesman.setName("Lucas");
            salesman.setSalary(2800);
            salesman.setPercentPerSold(10);
            salesman.setSoldAmount(1000);


            System.out.println(salesman.getCode());
            System.out.println(salesman.getSalary());
            System.out.println(salesman.getName());
            System.out.println(salesman.getSoldAmount());


            //o código só está permitindo nós não usarmos o default do swicth case pq a nossa classe employee foi definida como selead
        }
    }
    System.out.println(employee.getFullSalary());
    }
}