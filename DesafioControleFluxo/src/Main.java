import java.util.Scanner;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

                var scanner  = new Scanner(System.in);
                System.out.println("Digite o primeiro parâmetro");
                var  parametroUm = scanner.nextInt();
                System.out.println("Digite o segundo parâmetro");
                var parametroDois  = scanner.nextInt();





                try {
                    //chamando o método contendo a lógica de contagem
                    contar(parametroUm, parametroDois);

                }catch (ParametrosInvalidosException ex) {
                    System.out.println("O segundo parametro deve ser maior que o primeiro");
                }

            }
            static void contar(int parametroUm, int parametroDois ) throws ParametrosInvalidosException {
                if(parametroUm > parametroDois) {

                    throw new ParametrosInvalidosException();
                }

                int contagem = parametroDois - parametroUm;
                for (int i = 1;i<=contagem;i++) {
                    System.out.println("Imprimindo os números " +i);
                }
            }
        }



