import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
 // TODO: Conhecer e importar a classe Scanner
        //TODO: Exibir as mensagens para o nosso usuário
        
        //TODO: obter pela scanner os valores digitados no terminal

        // TODO: exibir a mensagem conta criada;
        var scanner = new Scanner(System.in);
        System.out.println("Olá, qual o seu nome ?");
        var userName = scanner.next();
        System.out.println("Por favor, digite o número da Agência");
        var numberAgency = scanner.next();
        System.out.printf(" Por favor %s, digite o número da conta:  \n", userName );
        var numberAccount = scanner.nextInt();
        System.out.println("Por favor digite o valor de Saldo :");
        var balance = scanner.nextFloat();
        System.out.printf("Olá %s, obrigado por criar uma conta em nosso banco,\n sua agência é %s, conta é %s,  o saldo digitado é R$ %s \n e já está disponível para saque. ", userName,numberAgency,numberAccount,balance);
        }
   
}