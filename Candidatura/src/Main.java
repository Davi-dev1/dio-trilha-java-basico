import java.sql.SQLOutput;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
     selecaoCandidatos();
        System.out.println("===========================");
     imprimirSelecionados();

        String [] candidatos = {"Felipe", "Marcia", "Júlia", " Paulo ", "Augusto" };
        for(String candidato : candidatos){
            entrandoEmContato(candidato);
        }
    }
    static void entrandoEmContato(String candidato){
        int tentativasRealizadas =1 ;
        boolean continuarTentando = true;
        boolean atendeu = false;
        do {
            atendeu = atender();
            continuarTentando = !atendeu;
            if(continuarTentando){
                tentativasRealizadas++;
            }else {
                System.out.println("Contato Realizado com sucesso !");
            }
        }while(continuarTentando && tentativasRealizadas < 3 );
    if(atendeu){
        System.out.println("===================");
        System.out.println("Conseguimos contato com "+ candidato +" Na "+tentativasRealizadas + " ° " +" tentativa");
    }else{
        System.out.println("Não conseguimos contato com "+ candidato + " número máximo de tentativas " +tentativasRealizadas +"  realizadas");
    }

    }



        static boolean atender(){
        return new Random().nextInt(3) == 1;//se o valor entre 1 e 3 for igual a 1 ele atendeu a chamada do código do contrário ele não atendeu
        }


        static void imprimirSelecionados(){
            String [] candidatos = {"Felipe", "Marcia", "Júlia", " Paulo ", "Augusto" };
            System.out.println("Imprimindo a lista de candidatos informando o indice do elemento ");
            for(int indice =0; indice < candidatos.length;indice++){
                System.out.println("O candidato de n° "+ (indice+1) +" é  " +candidatos[indice]);
            }


        }

        static void selecaoCandidatos(){
        String [] candidatos = {"Felipe", "Marcia", "Júlia", " Paulo ", "Augusto", "Monica ","Fabricio","Mirela ", " Daniela","John"};
    int candidatosSelecionados =0;
    int candidatosAtual =0;
    double salarioBase = 2000.0;
    while (candidatosSelecionados < 5 && candidatosAtual < candidatos.length){
        String candidato = candidatos[candidatosAtual];
        double salarioPrentendido = valorPretendido();
        System.out.println("O candidato " + candidato + " Solicitou esse valor " +salarioPrentendido);
        if(salarioBase >= salarioPrentendido) {
            System.out.println("O candidato " +candidato + " foi selecionado para a vaga ");

            candidatosSelecionados++;
            System.out.println("=================");

        }
        candidatosAtual++;
    }


    }
    static double valorPretendido(){
        return ThreadLocalRandom.current().nextDouble(1800,2200);
    }
    static void analisarCandidato(double salarioPretendido) {
    double salarioBase = 2000.0;
    if(salarioBase > salarioPretendido){
        System.out.println("Ligar Para o Candidato");
    }else if (salarioBase == salarioPretendido){
        System.out.println("Ligar para o candidato com contra proposta");
    }else{
        System.out.println("Aguradando o resultado dos demais candidatos");
    }
    }
        // to see how IntelliJ IDEA suggests fixing it.

    }
